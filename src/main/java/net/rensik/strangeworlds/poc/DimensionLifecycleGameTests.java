package net.rensik.strangeworlds.poc;

import dev.galacticraft.dynamicdimensions.api.DynamicDimensionRegistry;
import dev.galacticraft.dynamicdimensions.api.PlayerRemover;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.biome.Biomes;

public final class DimensionLifecycleGameTests {
    private static final ResourceLocation TEST_WORLD_ID =
            ResourceLocation.fromNamespaceAndPath(StrangeWorldsPoc.MOD_ID, "lifecycle_test_world");

    @GameTest(
            template = "minecraft:dimensionlifecyclegametests.empty",
            templateNamespace = StrangeWorldsPoc.MOD_ID,
            timeoutTicks = 100)
    public static void createUnloadReloadPreservesWorldData(GameTestHelper helper) {
        System.out.println("[STRANGE_WORLDS_POC] lifecycle test STARTED");

        MinecraftServer server = helper.getLevel().getServer();
        DynamicDimensionRegistry registry = DynamicDimensionRegistry.from(server);
        StrangeWorldsPoc.WorldCatalogData catalog = StrangeWorldsPoc.getWorldCatalog(server);
        catalog.remember(TEST_WORLD_ID, StrangeWorldsPoc.SAMPLE_PROFILE);
        ResourceKey<Level> key = ResourceKey.create(Registries.DIMENSION, TEST_WORLD_ID);
        BlockPos marker = new BlockPos(0, 100, 0);

        helper.assertTrue(registry.canCreateDimension(TEST_WORLD_ID), "Test dimension ID must be unused.");
        ServerLevel created = registry.createDynamicDimension(
                TEST_WORLD_ID,
                StrangeWorldsPoc.createSampleGenerator(server),
                StrangeWorldsPoc.createSampleDimensionType());
        helper.assertTrue(created != null, "Dynamic Dimensions should create the test world.");

        helper.runAfterDelay(1, () -> {
            ServerLevel level = server.getLevel(key);
            helper.assertTrue(level != null, "Created dimension should be registered after a tick.");
            level.getChunk(0, 0);
            helper.assertTrue(level.getBiome(marker).is(Biomes.DESERT),
                    "The prototype generator should use the desert biome source.");

            level.setBlock(marker, Blocks.DIAMOND_BLOCK.defaultBlockState(), 3);
            level.save(null, true, false);
            helper.assertTrue(registry.unloadDynamicDimension(TEST_WORLD_ID, PlayerRemover.DEFAULT),
                    "Dynamic Dimensions should unload the test world.");

            helper.runAfterDelay(1, () -> {
                helper.assertTrue(server.getLevel(key) == null, "Unloaded dimension should no longer be active.");
                helper.assertTrue(catalog.contains(TEST_WORLD_ID),
                        "The mod-owned catalog must retain the dimension identity after unload.");
                CompoundTag encoded = catalog.save(new CompoundTag(), server.registryAccess());
                StrangeWorldsPoc.WorldCatalogData decoded =
                        StrangeWorldsPoc.WorldCatalogData.load(encoded, server.registryAccess());
                helper.assertTrue(decoded.contains(TEST_WORLD_ID),
                        "The world catalog must serialize and deserialize its world identity.");

                ServerLevel restored = registry.loadDynamicDimension(
                        TEST_WORLD_ID,
                        StrangeWorldsPoc.createSampleGenerator(server),
                        StrangeWorldsPoc.createSampleDimensionType());
                helper.assertTrue(restored != null, "Dynamic Dimensions should reload the saved world.");

                helper.runAfterDelay(1, () -> {
                    ServerLevel reloaded = server.getLevel(key);
                    helper.assertTrue(reloaded != null, "Reloaded dimension should become active.");
                    helper.assertTrue(reloaded.getBlockState(marker).is(Blocks.DIAMOND_BLOCK),
                            "A block placed before unload must survive unload/reload.");

                    helper.assertTrue(registry.deleteDynamicDimension(TEST_WORLD_ID, PlayerRemover.DEFAULT),
                            "GameTest cleanup should delete its temporary dimension.");
                    catalog.forget(TEST_WORLD_ID);
                    helper.runAfterDelay(1, () -> {
                        helper.succeed();
                        System.out.println("[STRANGE_WORLDS_POC] lifecycle test PASSED");
                    });
                });
            });
        });
    }
}
