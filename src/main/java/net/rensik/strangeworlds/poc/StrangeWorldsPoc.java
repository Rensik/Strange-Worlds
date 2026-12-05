package net.rensik.strangeworlds.poc;

import com.mojang.logging.LogUtils;
import dev.galacticraft.dynamicdimensions.api.DynamicDimensionRegistry;
import dev.galacticraft.dynamicdimensions.api.PlayerRemover;
import dev.galacticraft.dynamicdimensions.api.event.DynamicDimensionLoadCallback;
import net.minecraft.commands.Commands;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.FixedBiomeSource;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import org.slf4j.Logger;

import java.util.Map;
import java.util.LinkedHashMap;
import java.util.OptionalLong;

@Mod(StrangeWorldsPoc.MOD_ID)
public final class StrangeWorldsPoc {
    public static final String MOD_ID = "strangeworlds_poc";
    public static final ResourceLocation SAMPLE_WORLD_ID =
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "sample_world");
    private static final Logger LOGGER = LogUtils.getLogger();
    static final String SAMPLE_PROFILE = "desert_noise_v1";
    private static final String RESTART_TEST_PROPERTY = "strangeworlds.restartTest";
    private static final ResourceLocation RESTART_TEST_WORLD_ID =
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "restart_persistence_test");
    private static final BlockPos RESTART_TEST_MARKER = new BlockPos(17, 100, -23);
    private static boolean restartTestComplete;
    private static boolean restartTestCreationRequested;
    private static int restartTestTicks;

    public StrangeWorldsPoc(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(this::registerCommands);
        NeoForge.EVENT_BUS.addListener(this::runRestartPersistenceTest);
        modEventBus.addListener(this::registerGameTests);

        // Dynamic Dimensions does not persist its own world catalog. Strange Worlds does.
        // Restore each known world using the generation profile recorded in our SavedData.
        DynamicDimensionLoadCallback.register((server, loader) -> {
            WorldCatalogData catalog = getWorldCatalog(server);
            for (Map.Entry<String, String> entry : catalog.entries().entrySet()) {
                ResourceLocation id = ResourceLocation.parse(entry.getKey());
                if (!SAMPLE_PROFILE.equals(entry.getValue())) {
                    LOGGER.error("Unknown generation profile '{}' for saved world {}", entry.getValue(), id);
                    continue;
                }
                ServerLevel loaded = loader.loadDynamicDimension(
                        id, createSampleGenerator(server), createSampleDimensionType());
                if (loaded == null) {
                    LOGGER.error("Failed to restore Strange Worlds prototype dimension {}", id);
                } else {
                    LOGGER.info("Restored Strange Worlds prototype dimension: {}", loaded.dimension().location());
                }
            }
        });
    }

    /**
     * CI-only two-process persistence test. The first server process creates and saves a
     * dynamic dimension, then exits normally. A second process must restore it from the
     * mod-owned SavedData catalog and find the marker block in its saved chunk.
     */
    private void runRestartPersistenceTest(ServerTickEvent.Post event) {
        String mode = System.getProperty(RESTART_TEST_PROPERTY, "");
        if (mode.isBlank() || restartTestComplete) {
            return;
        }

        MinecraftServer server = event.getServer();
        if (++restartTestTicks > 200) {
            failRestartPersistenceTest(server, "Timed out waiting for the dynamic dimension.");
            return;
        }

        ResourceKey<Level> key = ResourceKey.create(Registries.DIMENSION, RESTART_TEST_WORLD_ID);
        ServerLevel level = server.getLevel(key);

        if ("prepare".equals(mode)) {
            if (!restartTestCreationRequested) {
                WorldCatalogData catalog = getWorldCatalog(server);
                if (catalog.contains(RESTART_TEST_WORLD_ID) || level != null) {
                    failRestartPersistenceTest(server, "Test dimension already exists; refusing to overwrite it.");
                    return;
                }

                ServerLevel created = DynamicDimensionRegistry.from(server).createDynamicDimension(
                        RESTART_TEST_WORLD_ID,
                        createSampleGenerator(server),
                        createSampleDimensionType());
                if (created == null) {
                    failRestartPersistenceTest(server, "Dynamic Dimensions could not create the restart-test world.");
                    return;
                }

                catalog.remember(RESTART_TEST_WORLD_ID, SAMPLE_PROFILE);
                restartTestCreationRequested = true;
                LOGGER.info("[STRANGE_WORLDS_POC] restart persistence creation requested");
                return;
            }

            if (level == null) {
                return;
            }

            level.getChunkAt(RESTART_TEST_MARKER);
            level.setBlock(RESTART_TEST_MARKER, Blocks.DIAMOND_BLOCK.defaultBlockState(), 3);
            level.save(null, true, false);
            LOGGER.info("[STRANGE_WORLDS_POC] restart persistence PREPARED");
            restartTestComplete = true;
            server.halt(false);
            return;
        }

        if ("verify".equals(mode)) {
            if (level == null) {
                return;
            }

            level.getChunkAt(RESTART_TEST_MARKER);
            if (!level.getBlockState(RESTART_TEST_MARKER).is(Blocks.DIAMOND_BLOCK)) {
                failRestartPersistenceTest(server, "Marker block was not restored after process restart.");
                return;
            }

            LOGGER.info("[STRANGE_WORLDS_POC] restart persistence PASSED");
            restartTestComplete = true;
            server.halt(false);
            return;
        }

        failRestartPersistenceTest(server, "Unknown restart-test mode: " + mode);
    }

    private static void failRestartPersistenceTest(MinecraftServer server, String reason) {
        LOGGER.error("[STRANGE_WORLDS_POC] restart persistence FAILED: {}", reason);
        restartTestComplete = true;
        server.halt(false);
    }

    private void registerGameTests(RegisterGameTestsEvent event) {
        event.register(DimensionLifecycleGameTests.class);
    }

    private void registerCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("swpoc")
                .requires(source -> source.hasPermission(2))
                .then(Commands.literal("create").executes(context ->
                        create(context.getSource().getServer(), context.getSource())))
                .then(Commands.literal("visit").executes(context ->
                        visit(context.getSource().getServer(), context.getSource().getPlayerOrException())))
                .then(Commands.literal("unload").executes(context ->
                        unload(context.getSource().getServer(), context.getSource())))
                .then(Commands.literal("load").executes(context ->
                        load(context.getSource().getServer(), context.getSource())))
                .then(Commands.literal("status").executes(context ->
                        status(context.getSource().getServer(), context.getSource()))));
    }

    private static int create(MinecraftServer server, net.minecraft.commands.CommandSourceStack source) {
        DynamicDimensionRegistry registry = DynamicDimensionRegistry.from(server);
        WorldCatalogData catalog = getWorldCatalog(server);
        ResourceKey<Level> key = ResourceKey.create(Registries.DIMENSION, SAMPLE_WORLD_ID);
        if (server.getLevel(key) != null) {
            source.sendSuccess(() -> Component.literal("The sample dimension is already loaded."), true);
            return 0;
        }

        ServerLevel level = catalog.contains(SAMPLE_WORLD_ID)
                ? registry.loadDynamicDimension(SAMPLE_WORLD_ID, createSampleGenerator(server), createSampleDimensionType())
                : registry.createDynamicDimension(SAMPLE_WORLD_ID, createSampleGenerator(server), createSampleDimensionType());

        if (level == null) {
            source.sendFailure(Component.literal("Dynamic Dimensions could not create/load the sample dimension. Check the log."));
            return 0;
        }

        catalog.remember(SAMPLE_WORLD_ID, SAMPLE_PROFILE);
        source.sendSuccess(() -> Component.literal("Sample dimension created/loaded. Run /swpoc visit after the next tick."), true);
        return 1;
    }

    private static int visit(MinecraftServer server, ServerPlayer player) {
        ResourceKey<Level> key = ResourceKey.create(Registries.DIMENSION, SAMPLE_WORLD_ID);
        ServerLevel level = server.getLevel(key);
        if (level == null) {
            player.sendSystemMessage(Component.literal("The sample dimension is not loaded. Run /swpoc create or /swpoc load first."));
            return 0;
        }

        int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, 0, 0) + 1;
        player.teleportTo(level, 0.5, y, 0.5, player.getYRot(), player.getXRot());
        player.sendSystemMessage(Component.literal("Entered the Strange Worlds sample dimension."));
        return 1;
    }

    private static int unload(MinecraftServer server, net.minecraft.commands.CommandSourceStack source) {
        ResourceKey<Level> key = ResourceKey.create(Registries.DIMENSION, SAMPLE_WORLD_ID);
        if (server.getLevel(key) == null) {
            source.sendFailure(Component.literal("The sample dimension is not currently loaded."));
            return 0;
        }

        boolean unloaded = DynamicDimensionRegistry.from(server)
                .unloadDynamicDimension(SAMPLE_WORLD_ID, PlayerRemover.DEFAULT);
        source.sendSuccess(() -> Component.literal(unloaded
                ? "Sample dimension unloaded and saved. Its world data was retained."
                : "The sample dimension could not be unloaded."), true);
        return unloaded ? 1 : 0;
    }

    private static int load(MinecraftServer server, net.minecraft.commands.CommandSourceStack source) {
        DynamicDimensionRegistry registry = DynamicDimensionRegistry.from(server);
        WorldCatalogData catalog = getWorldCatalog(server);
        ResourceKey<Level> key = ResourceKey.create(Registries.DIMENSION, SAMPLE_WORLD_ID);
        if (server.getLevel(key) != null) {
            source.sendSuccess(() -> Component.literal("The sample dimension is already loaded."), true);
            return 0;
        }
        if (!catalog.contains(SAMPLE_WORLD_ID)) {
            source.sendFailure(Component.literal("No saved sample dimension exists yet. Run /swpoc create first."));
            return 0;
        }

        ServerLevel level = registry.loadDynamicDimension(
                SAMPLE_WORLD_ID, createSampleGenerator(server), createSampleDimensionType());
        source.sendSuccess(() -> Component.literal(level == null
                ? "The sample dimension could not be restored."
                : "Sample dimension restored from saved world data."), true);
        return level == null ? 0 : 1;
    }

    private static int status(MinecraftServer server, net.minecraft.commands.CommandSourceStack source) {
        WorldCatalogData catalog = getWorldCatalog(server);
        ResourceKey<Level> key = ResourceKey.create(Registries.DIMENSION, SAMPLE_WORLD_ID);
        boolean known = catalog.contains(SAMPLE_WORLD_ID);
        boolean loaded = server.getLevel(key) != null;
        source.sendSuccess(() -> Component.literal(
                "Sample world: known=" + known + ", loaded=" + loaded + ", id=" + SAMPLE_WORLD_ID), false);
        return 1;
    }

    static WorldCatalogData getWorldCatalog(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(
                WorldCatalogData.FACTORY, "strangeworlds_poc_world_catalog");
    }

    static final class WorldCatalogData extends SavedData {
        private static final String PROFILES_KEY = "world_profiles";
        static final SavedData.Factory<WorldCatalogData> FACTORY =
                new SavedData.Factory<>(WorldCatalogData::new, WorldCatalogData::load, null);

        private final Map<String, String> worldProfiles = new LinkedHashMap<>();

        static WorldCatalogData load(CompoundTag tag, HolderLookup.Provider registries) {
            WorldCatalogData data = new WorldCatalogData();
            CompoundTag profiles = tag.getCompound(PROFILES_KEY);
            for (String id : profiles.getAllKeys()) {
                data.worldProfiles.put(id, profiles.getString(id));
            }
            return data;
        }

        @Override
        public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
            CompoundTag profiles = new CompoundTag();
            worldProfiles.forEach(profiles::putString);
            tag.put(PROFILES_KEY, profiles);
            return tag;
        }

        void remember(ResourceLocation id, String profile) {
            String key = id.toString();
            if (!profile.equals(worldProfiles.put(key, profile))) {
                setDirty();
            }
        }

        boolean contains(ResourceLocation id) {
            return worldProfiles.containsKey(id.toString());
        }

        Map<String, String> entries() {
            return Map.copyOf(worldProfiles);
        }

        void forget(ResourceLocation id) {
            if (worldProfiles.remove(id.toString()) != null) {
                setDirty();
            }
        }
    }

    static ChunkGenerator createSampleGenerator(MinecraftServer server) {
        // Use the registered vanilla Overworld noise settings directly instead of copying
        // the live Overworld generator. GameTest servers may use a non-noise Overworld
        // generator, but this POC profile must remain the same in every run environment.
        Holder<Biome> desert = server.registryAccess()
                .registryOrThrow(Registries.BIOME)
                .getHolderOrThrow(Biomes.DESERT);
        var overworldNoiseSettings = server.registryAccess()
                .registryOrThrow(Registries.NOISE_SETTINGS)
                .getHolderOrThrow(NoiseGeneratorSettings.OVERWORLD);
        return new NoiseBasedChunkGenerator(new FixedBiomeSource(desert), overworldNoiseSettings);
    }

    static DimensionType createSampleDimensionType() {
        // A fresh DimensionType instance is required for each dynamic dimension.
        return new DimensionType(
                OptionalLong.empty(), true, false, false, true, 1.0,
                false, false, -64, 384, 384, BlockTags.INFINIBURN_OVERWORLD,
                BuiltinDimensionTypes.OVERWORLD_EFFECTS, 0.0F,
                new DimensionType.MonsterSettings(false, true, UniformInt.of(0, 7), 0));
    }
}
