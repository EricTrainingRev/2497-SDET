---
name: Milestone Work
description: Execute the current milestone from AGENTS.md end-to-end — implement it, test it, verify acceptance criteria, update milestone status, and report the completed work to the user when the milestone is finished.
---

# Milestone Work

You are executing exactly one milestone of the Nimbus weather prediction app, as defined in `AGENTS.md`.

## When to use

Use when the user asks to start, continue, or finish the current milestone, or asks for the next milestone of the project.

## Workflow

1. **Load project context.** Read `AGENTS.md` in the project root in full. Find `## 7. Milestones` and identify the current milestone: the first milestone whose `Status:` line is not `Complete`. If every milestone is complete, tell the user and propose stretch work or a new plan instead of inventing scope.

2. **Read the sections that apply.** Follow the architecture (§3), API contract (§4), aggregation rules (§2), testing strategy (§5), and tooling decisions (§6) for everything in this milestone. If an open decision (§8) blocks the work, ask the user before choosing.

3. **Check repo and environment state.** Inspect existing files and `git status`. Check that Maven works (`mvn -v`, or `./mvnw -v` on Unix / `mvnw.cmd -v` on Windows). If it is missing, resolve that as part of the foundation milestone (install Maven or add the wrapper) and tell the user what you did.

4. **Mark the milestone in progress.** Change that milestone's `Status:` in `AGENTS.md` to `In progress (YYYY-MM-DD)`.

5. **Implement only this milestone.** Keep changes scoped to its deliverables and consistent with the decisions in `AGENTS.md`. Do not start later milestones. If you need to add a dependency or diverge from the plan, confirm with the user first.

6. **Write tests alongside the code.** Follow §5 for the layer you are building: unit tests for pure logic, WireMock with captured JSON fixtures for client contract tests, `@WebMvcTest` for web slices, Rest Assured for integration tests. The default test run must never touch the live network; live tests carry `@Tag("live")`.

7. **Verify the acceptance criteria.** Run the full default test suite (for example `mvn test`) and any startup check the milestone requires. Compare the results with the milestone's **Done when** line. Fix all failures before reporting completion. Never mark a milestone complete with failing tests or unmet criteria. If you are blocked, report exactly what is blocking.

8. **Close out the milestone.**
   - Update `AGENTS.md`: set the milestone's `Status:` to `Complete (YYYY-MM-DD)`.
   - Add the short note required by §7 to `README.md` (create the file if it does not exist).

9. **Report to the user.** When the milestone is finished, always present a concise completion report containing:
   - Milestone ID and name, and its new status.
   - What was built, in plain language.
   - Files added or changed, with repo-relative paths.
   - Commands run and their results (build status, test counts, pass/fail).
   - How each **Done when** criterion is satisfied.
   - Any decisions, deviations from the plan, new risks, or open questions.
   - The next milestone and what it covers. Stop and wait for the user before starting it.

## Rules

- Work on one milestone at a time; never skip or reorder milestones unless the user explicitly asks.
- Only report results you verified by actually running the commands.
- Use the working name and package from `AGENTS.md` unless the user overrides them.
- Keep secrets out of the repository. Open-Meteo needs no API key, so no credentials should appear in code, config, or logs.
- If a tool or the network is unavailable, say so plainly rather than fabricating output.
