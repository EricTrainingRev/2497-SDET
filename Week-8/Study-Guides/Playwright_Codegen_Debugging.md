# Playwright: Codegen & Debugging

## Table of Contents

* [1. Codegen](#1-codegen)
* [2. Codegen Limitations](#2-codegen-limitations)
* [3. Traces & the Trace Viewer](#3-traces--the-trace-viewer)
* [4. When to Use Traces](#4-when-to-use-traces)

***

## 1. Codegen

**Codegen is Playwright's code generation tool: it records your interactions with a page and writes the corresponding test script.** It's great for getting started or scaffolding tests quickly.

```bash
npx playwright codegen https://example.com
```

This opens a browser where you can interact with the page. Playwright outputs the corresponding test code in your chosen language as you go.

| What Codegen does well | Why |
| :--- | :--- |
| **Fast prototyping** | Generate test scripts without writing everything manually |
| **Accurate selectors** | Uses robust locators like `getByRole`, `getByText`, and `getByLabel` |
| **Captures actions** | Records clicks, typing, navigation, and other common interactions |
| **Multi-language support** | Generates JavaScript, TypeScript, Python, Java, and .NET |

[↑ Back to Table of Contents](#table-of-contents)

***

## 2. Codegen Limitations

**Codegen is a starting point, not a finished test.** It records what you did, not what the app should guarantee.

| Where Codegen struggles | What to do about it |
| :--- | :--- |
| **Complex logic** | Conditional flows, loops, and dynamic data need hand-written code |
| **Assertions** | Generates minimal assertions — add meaningful checks manually |
| **Test structure** | Doesn't organize tests into reusable functions or fixtures |
| **Performance** | Won't include retries, timeouts, or advanced configuration |
| **Over-recording** | May capture unnecessary steps — trim for maintainability |
| **State dependence** | Selectors are generated for the current page state — dynamic content or parallel tests may need selector updates |

**Best practice:** use codegen as a scaffold, then refine:
- Add meaningful assertions.
- Remove redundant steps.
- Apply fixtures and reusable patterns for scalability.

> [!WARNING]
> **Codegen selectors are state-dependent.** They're created against the page exactly as it was when you recorded — if content loads dynamically or tests run in parallel, the generated selectors may not match. Treat generated code as a draft, not a contract.

[↑ Back to Table of Contents](#table-of-contents)

***

## 3. Traces & the Trace Viewer

**Traces capture a full record of a test run** — actions, network events, console logs, and DOM snapshots — viewable in the Trace Viewer's visual timeline.

| Resource in the Trace Viewer | What it shows |
| :--- | :--- |
| **Action timeline** | Chronological list of all actions (clicks, navigations, assertions) |
| **DOM snapshots** | Exact page state before and after each action |
| **Network requests** | All network calls, including headers and payloads |
| **Console logs & errors** | Console output and errors thrown during execution |
| **Screenshots & videos** | Visual evidence of what happened at each step |
| **Selectors & locators** | Which elements each action targeted |

Enable traces for failed tests or specific debugging sessions via the `trace` option in `playwright.config.ts`:

```ts
use: {
  trace: 'on-first-retry', // Collect trace only when a test fails and retries
}
```

> [!TIP]
> **`on-first-retry` is the sweet spot for CI.** You get a trace exactly when a test is flaky — the failure you actually need to debug — without paying the storage cost of tracing every passing run.

[↑ Back to Table of Contents](#table-of-contents)

***

## 4. When to Use Traces

**Use the Trace Viewer when you need to see what the browser actually did.**

| Use traces when... | Avoid or limit traces when... |
| :--- | :--- |
| A test fails intermittently (flaky) and you need the sequence of events | Running large suites where tracing slows execution |
| Debugging complex workflows with multiple pages, frames, or network calls | Tests that don't need deep debugging (e.g. simple smoke tests) |
| Reviewing behavior in CI where you can't watch the browser | Storage is constrained — traces consume disk space quickly |
| Sharing detailed failure context with your team | When the failure is obvious and easy to reproduce locally |

> [!NOTE]
> **Traces are a debugging tool, not a default.** Collect them on failure (or on first retry) rather than for every test — the combination of `trace: 'on-first-retry'` and retries gives you the failure evidence without the overhead.

[↑ Back to Table of Contents](#table-of-contents)
