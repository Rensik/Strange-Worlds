# Design decisions

This area records individual decisions when a durable decision record is useful.

## Recording rules

- Record only decisions that have actually been confirmed.
- Keep recommendations, assumptions, and unresolved questions clearly labeled.
- Link each record to the relevant section of the current design specification.
- When a decision changes, preserve its history and update the current specification; do not silently rewrite the record of what was previously decided.
- The current design specification remains the consolidated authority. This directory supplements it rather than replacing it.

Not every discussion needs a separate decision file. Use individual records when a decision has important rationale, dependencies, or implementation consequences that deserve a traceable history.
