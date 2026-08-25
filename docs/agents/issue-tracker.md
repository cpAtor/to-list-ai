# Issue tracker: Local Markdown

Issues and PRDs for this repo live as markdown files in `.scratch/`.

## Conventions

- One feature per directory: `.scratch/<feature-slug>/`
- The PRD is `.scratch/<feature-slug>/PRD.md`
- Implementation issues are `.scratch/<feature-slug>/issues/<NN>-<slug>.md`, numbered from `01`
- Triage state is recorded as a `Status:` line near the top of each issue file (see `triage-labels.md` for the role strings)
- Comments and conversation history append to the bottom of the file under a `## Comments` heading

## When a skill says "publish to the issue tracker"

Create a new file under `.scratch/<feature-slug>/` (creating the directory if needed).

## When a skill says "fetch the relevant ticket"

Read the file at the referenced path. The user will normally pass the path or the issue number directly.

## Wayfinding operations

- A wayfinder map lives at `.scratch/<effort-slug>/wayfinder-map.md`.
- Child decision tickets live under `.scratch/<effort-slug>/decisions/`.
- Maps and tickets record `Status`, `Label`, and `Assignee` near the top.
- A child ticket links its map through `Parent`.
- Because this local tracker has no native dependency relationship, tickets use a `Blocked by` section containing links to named tickets.
- An open, unassigned ticket whose `Blocked by` links all point to closed tickets is on the frontier.
- Claim a ticket by changing `Assignee: unassigned` before working it.
- Resolve a ticket by appending a `## Resolution` section, changing `Status` to `closed`, and adding a one-line linked gist to the map's `Decisions so far` section.
