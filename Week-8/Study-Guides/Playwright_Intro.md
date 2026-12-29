# Playwright: Foundations & Setup

## Table of Contents

* [1. What is Playwright](#1-what-is-playwright)
* [2. Installing Playwright](#2-installing-playwright)
* [3. Browser Management](#3-browser-management)
* [4. Your First Test](#4-your-first-test)

***

## 1. What is Playwright

**Playwright** is a modern, open-source framework for end-to-end web testing. It combines a browser automation library with a test runner, letting you drive real browsers and assert on real page state from a single tool.

| Capability | What it means |
| :--- | :--- |
| **Cross-browser & cross-platform** | Runs on Chromium, WebKit, and Firefox across Windows, Linux, and macOS — locally or in CI, headless or headed. |
| **Multi-language** | Official support for TypeScript, JavaScript, Python, .NET, and Java. |
| **Mobile web testing** | Emulates Chrome for Android and Mobile Safari using the same engines as desktop. |
| **Reliable tests** | Built-in auto-waiting and web-first assertions eliminate most flaky-test causes. |
| **Rich debugging** | Captures traces, videos, and screenshots to troubleshoot failures. |
| **No limits** | Handles multiple tabs, origins, and users; supports Shadow DOM and frames. |
| **Full isolation** | Each test runs in its own browser context (like a fresh profile) for clean, independent runs. |
| **Efficient authentication** | Log in once, save the state, and reuse it across tests for speed and consistency. |

> [!NOTE]
> Playwright is both a **library** (drive a browser from any script) and a **test runner** (`@playwright/test`). These notes use the test-runner flavor, where `test()` and `expect()` come from `@playwright/test`.

[↑ Back to Table of Contents](#table-of-contents)

***

## 2. Installing Playwright

**Installing Playwright is a single command that scaffolds a complete test project.** Open a console and run:

```bash
npm init playwright@latest
```

You'll be prompted to pick TypeScript or JavaScript, choose a tests folder, and optionally add CI workflow files. Playwright also downloads browser binaries (Chromium, Firefox, WebKit) so you can test across all major browsers right away.

| Artifact | Purpose |
| :--- | :--- |
| **`playwright.config.ts`** | Central place for test settings (browsers, timeouts, retries, etc.) |
| **`package.json` + lock file** | Project dependencies |
| **`tests/`** | Minimal starter test |
| **Browser binaries** | Chromium, Firefox, and WebKit for local and CI testing |

> [!TIP]
> The browser binaries are downloaded separately from the npm package. If a fresh checkout is missing them, `npx playwright install` fetches them without re-running the scaffold.

[↑ Back to Table of Contents](#table-of-contents)

***

## 3. Browser Management

**Playwright runs the same tests across multiple browsers, devices, or configurations through "projects".** Each project declares its own browser, device emulation, or custom settings, all managed in `playwright.config.ts`.

```ts
// playwright.config.ts
import { defineConfig, devices } from '@playwright/test';

export default defineConfig({
  projects: [
    { name: 'chromium', use: devices['Desktop Chrome'] },
    { name: 'firefox', use: devices['Desktop Firefox'] },
    { name: 'webkit', use: devices['Desktop Safari'] },
    { name: 'Mobile Chrome', use: devices['Pixel 5'] },
    { name: 'Mobile Safari', use: devices['iPhone 12'] },
  ],
});
```

With this setup, Playwright automatically runs every test in all five projects — three desktop engines plus two mobile emulations.

### 3.1 Using a Local Browser

By default, Playwright downloads and manages its own browser binaries for reliability and consistency. To point Playwright at a locally installed browser instead (for example, to test a custom build or a specific browser version), set the `executablePath` option in a project's `use` configuration:

```ts
// Example: Use a local Chrome installation
{
  name: 'local-chrome',
  use: {
    channel: undefined, // unset Playwright-managed channel
    executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', // Windows path example
  },
}
```

> [!NOTE]
> Prefer Playwright-managed browsers unless you have a concrete reason (custom build, pinned version). Managed binaries are version-locked to the Playwright release, which keeps results reproducible across machines.

[↑ Back to Table of Contents](#table-of-contents)

***

## 4. Your First Test

**Playwright tests are simple in concept: perform actions, then make assertions.** Playwright automatically waits for elements to be ready, so you don't need manual waits.

```javascript
import { test, expect } from '@playwright/test';

test('has title', async ({ page }) => {
  await page.goto('https://playwright.dev/');
  await expect(page).toHaveTitle(/Playwright/);
});

test('get started link', async ({ page }) => {
  await page.goto('https://playwright.dev/');
  await page.getByRole('link', { name: 'Get started' }).click();
  await expect(page.getByRole('heading', { name: 'Installation' })).toBeVisible();
});
```

**Actions & Navigation:**
- Navigate to pages with `page.goto()`
- Interact with elements using locators (click, fill, check/uncheck, hover, select options)
- Most actions are available as methods on locators

**Assertions:**
- Use `expect()` for checks (visibility, text, title, URL)
- Async matchers wait for conditions, reducing flakiness
- Generic matchers like `toEqual`, `toContain`, and `toBeTruthy` are also available

**Test Isolation:**
- Each test runs in its own isolated browser context (like a fresh profile)
- Tests never interfere with each other, keeping runs reliable

```mermaid
flowchart LR
    A[Launch browser] --> B[New context]
    B --> C[New page]
    C --> D[Perform action]
    D --> E[Assert state]
    E --> F[Teardown]
```

| Step | What happens |
| :--- | :--- |
| **Launch browser** | Starts the browser process (once per worker). |
| **New context** | Creates an isolated profile for the test. |
| **New page** | Opens a tab inside the context. |
| **Perform action** | Navigates, clicks, fills, or otherwise drives the page. |
| **Assert state** | Web-first assertions wait until the condition holds. |
| **Teardown** | Context and browser close automatically; nothing leaks to the next test. |

> [!IMPORTANT]
> **Isolation is per-test, not per-file.** Every `test()` gets a fresh context, so state set in one test (cookies, localStorage, logged-in sessions) never bleeds into another. This is the default — you don't have to opt in.

[↑ Back to Table of Contents](#table-of-contents)
