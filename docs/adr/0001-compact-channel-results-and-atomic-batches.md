# Compact Channel results and atomic batches

Status: accepted

The Channel contract uses compact, structured Agent Results so ChatGPT can understand outcomes without receiving redundant records, internal metadata, or presentation detail. User-facing adapters may hide machine references such as receipt IDs. Multi-change requests use a constrained list of typed Planning Operations with all-or-nothing semantics; schema validation checks shape, while the Planning Core checks ordering, authorization, conflicts, and other domain rules.
