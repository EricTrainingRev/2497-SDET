# Playwright: Test Fixtures

## Table of Contents

* [1. What Are Fixtures?](#1-what-are-fixtures)
* [2. Built-in Fixtures](#2-built-in-fixtures)
* [3. Custom Fixtures](#3-custom-fixtures)
* [4. Fixture Best Practices](#4-fixture-best-practices)

***

## 1. What Are Fixtures?

**Fixtures are reusable building blocks that provide context and resources to your tests.** They set up things like browser pages, test data, or authentication before each test runs, and clean up afterward. Fixtures make tests modular, maintainable, and DRY (Don't Repeat Yourself).

Instead of repeating setup code in every test:

```javascript
import { chromium } from '@playwright/test';

// Without fixtures — setup repeated in every test
test('one', async () => {
  const browser = await chromium.launch();
  const context = await browser.newContext();
  const page = await context.newPage();
  // ... test body ...
  await browser.close();
});
```

you declare the resource once and inject it:

```javascript
test('one', async ({ page }) => {
  // page is ready, isolated, and cleaned up automatically
});
```

[↑ Back to Table of Contents](#table-of-contents)

***

## 2. Built-in Fixtures

**Playwright provides several fixtures out of the box.** You inject them by destructuring from the test function's arguments.

| Fixture | Provides |
| :--- | :--- |
| `page` | A new browser tab for each test (isolated context) |
| `browser` | The browser instance itself |
| `context` | The browser context (like a fresh user profile) |
| `request` | An `APIRequestContext` for making HTTP requests |

```javascript
import { test, expect } from '@playwright/test';

test('uses the page fixture', async ({ page }) => {
  await page.goto('https://playwright.dev/');
  await expect(page).toHaveTitle(/Playwright/);
});

test('uses context and browser', async ({ context, browser }) => {
  const page = await context.newPage();
  await page.goto('https://playwright.dev/');
  await expect(page).toHaveTitle(/Playwright/);

  // The browser fixture is available too — e.g. to report the engine version
  console.log(`Engine: ${browser.browserType().name()} ${browser.version()}`);
});
```

> [!NOTE]
> `page` is built on top of `context`, which is built on top of `browser`. When you ask for `page`, Playwright resolves the whole chain — and each test still gets its own isolated context.

[↑ Back to Table of Contents](#table-of-contents)

***

## 3. Custom Fixtures

**Define your own fixtures to share setup/teardown logic or resources across tests.** Custom fixtures are typically defined in a separate file using `test.extend()`:

```typescript
// fixtures.ts
import { test as base } from '@playwright/test';

// Type the fixture so `myUser` is type-safe in tests (required under strict TS)
export interface MyUser {
  name: string;
  role: string;
}

export const test = base.extend<{ myUser: MyUser }>({
  // Define a custom fixture
  myUser: async ({}, use) => {
    const user: MyUser = { name: 'Alice', role: 'admin' };
    await use(user); // makes `myUser` available in tests
  },
});
```

```typescript
// my-test.spec.ts
import { expect } from '@playwright/test';
import { test } from './fixtures';

test('uses custom fixture', async ({ myUser }) => {
  expect(myUser.name).toBe('Alice');
});
```

The `use` function is how you provide the fixture value to your tests. You call `await use(resource)` inside your fixture definition, and that resource becomes available as an argument in your test — just like built-in fixtures such as `page` and `request`. Code before `use()` runs as setup; code after it runs as teardown after the test finishes.

You can create fixtures for anything your tests need:

| Fixture idea | Example |
| :--- | :--- |
| **Test users or auth tokens** | A logged-in user object |
| **Mock servers or API clients** | A stubbed backend client |
| **Database connections or seeded data** | A connection with known rows |
| **Custom browser contexts** | A context with special settings |
| **Temporary files or directories** | A scratch dir per test |

> [!IMPORTANT]
> **The fixture value only exists inside `use()`.** Everything after `await use(...)` runs as teardown — after the test body completes. This is what makes fixtures safe: setup and cleanup are always paired, even when a test fails mid-way.

[↑ Back to Table of Contents](#table-of-contents)

***

## 4. Fixture Best Practices

**Fixtures keep tests DRY, modular, and easy to maintain.** A few rules of thumb:

- **Fixtures can be async** and support setup/teardown logic — use `await use()` for the value, and put cleanup after it.
- **You can override built-in fixtures** — for example, a `page` that is pre-authenticated or pre-configured.
- **Use fixtures to avoid repeating setup code** — if three tests need the same user, make it a fixture, not a copy-paste.
- **Authentication is a natural fixture** — Playwright can save login state and reuse it across tests; a fixture is the place to load that state so every test starts signed in.

> [!TIP]
> **Start with the built-ins, extend when you repeat yourself.** If you catch yourself writing the same three setup lines in every test, that's the moment to extract a custom fixture — not before.

[↑ Back to Table of Contents](#table-of-contents)
