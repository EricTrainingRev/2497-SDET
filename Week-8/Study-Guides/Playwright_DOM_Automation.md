# Playwright: Navigating & Automating the DOM

## Table of Contents

* [1. Locators: The getBy* Family](#1-locators-the-getby-family)
* [2. CSS & XPath Selectors](#2-css--xpath-selectors)
* [3. Chaining, Scoping & Filtering](#3-chaining-scoping--filtering)
    * [3.1 Handling Dialog Pop-Ups](#31-handling-dialog-pop-ups)
* [4. Element Interaction](#4-element-interaction)
* [5. Web-First Assertions](#5-web-first-assertions)
    * [5.1 Common Assertions](#51-common-assertions)
    * [5.2 Auto-Retrying vs Non-Retrying](#52-auto-retrying-vs-non-retrying)
    * [5.3 Generic Matchers](#53-generic-matchers)

***

## 1. Locators: The getBy* Family

**Locators are Playwright's way to find elements and then act on or assert about them.** The `getBy*` methods select elements the way a user perceives them — by role, label, or visible text — which makes tests readable and resilient to markup changes.

| Method | Finds elements by | Example |
| :--- | :--- | :--- |
| `getByRole(role, options)` | ARIA role + accessible name | `getByRole('button', { name: 'Submit' })` |
| `getByText(text, options)` | Visible text | `getByText('Welcome')` |
| `getByLabel(label, options)` | Associated form label | `getByLabel('Email')` |
| `getByPlaceholder(placeholder, options)` | Placeholder attribute | `getByPlaceholder('Search')` |
| `getByTestId(testId)` | `data-testid` attribute | `getByTestId('login-button')` |

```javascript
// By role — the most robust: matches how assistive tech perceives the page
await page.getByRole('button', { name: 'Submit' }).click();

// By visible text
await page.getByText('Welcome').isVisible();

// By associated label (form controls)
await page.getByLabel('Email').fill('user@example.com');

// By placeholder
await page.getByPlaceholder('Search').fill('Playwright');

// By data-testid — stable even when text or structure changes
await page.getByTestId('login-button').click();
```

> [!TIP]
> **Prefer role, label, and test ID locators.** They mirror how users and assistive technology perceive the page, so they survive markup refactors that would break text or position based selectors.

[↑ Back to Table of Contents](#table-of-contents)

***

## 2. CSS & XPath Selectors

**When the `getBy*` family doesn't fit, `locator()` accepts standard CSS or XPath selectors.** These give you the full selector language for cases like attribute matching, descendant traversal, or legacy markup.

```javascript
// By class
await page.locator('.my-class').click();

// By id
await page.locator('#main-header').isVisible();

// By tag
await page.locator('button').first().click();

// By attribute
await page.locator('input[type="email"]').fill('user@example.com');

// By descendant
await page.locator('.form-section input[type="password"]').fill('secret');

// By multiple classes
await page.locator('button.primary.cta').click();

// XPath example
await page.locator('//button[text()="OK"]').click();
```

| Aspect | `getBy*` locators | CSS / XPath |
| :--- | :--- | :--- |
| **Readability** | Intent-revealing (`getByRole('button', { name: 'Save' })`) | Selector soup (`div > form .btn.save`) |
| **Stability** | Resilient to class/id churn | Brittle when markup or classes change |
| **Accessibility** | Matches user-perceived roles and names | No role awareness |
| **Power** | Covers common strategies | Full selector language |

> [!WARNING]
> **Avoid brittle selectors like deeply nested CSS or XPath unless necessary.** A selector that depends on the exact DOM hierarchy breaks on the smallest layout change; a role-based locator does not.

[↑ Back to Table of Contents](#table-of-contents)

***

## 3. Chaining, Scoping & Filtering

**Locators compose: chain them to drill down, scope them to a region, filter them by content, and pick by position.** This keeps selectors short and targeted.

```javascript
// Chaining: find a list, then a specific item in it
await page.getByRole('list').getByText('Item 1').click();

// Scoping: search only inside a section of the page
const sidebar = page.getByTestId('sidebar');
await sidebar.getByRole('link', { name: 'Settings' }).click();

// Filtering: a table row containing a cell value, then a button in that row
await page.locator('tr').filter({ hasText: 'John Doe' }).locator('button.edit').click();

// Position: first, nth (zero-based), last
await page.locator('button.action').first().click();
await page.locator('ul > li').nth(2).click(); // third item — index is zero-based
await page.locator('button.delete').last().click();
```

> [!NOTE]
> **`.nth()` is zero-based.** `.nth(0)` is the first match, `.nth(2)` the third. This is a common off-by-one source when porting from tools with 1-based indexing.

### 3.1 Handling Dialog Pop-Ups

**By default, Playwright auto-dismisses `alert`, `confirm`, and `prompt` dialogs** so they never block a test. When you need to assert on the dialog, assert its text, or actually interact with it, you must register a handler — otherwise you're just verifying a dialog you never saw.

The `page.on('dialog', handler)` method tells Playwright what to do with every dialog emitted by the page. The handler receives a [`Dialog`](https://playwright.dev/docs/api/class-dialog) object and must call one of its response methods. **If no handler is attached, Playwright calls `dialog.dismiss()` automatically.**

```javascript
// Confirm the dialog message and accept it
page.on('dialog', async (dialog) => {
  console.log(`Dialog message: ${dialog.message()}`);
  await dialog.accept();
});

// Trigger the action that opens the dialog
await page.getByRole('button', { name: 'Delete' }).click();
```

| Dialog method | Purpose |
| :--- | :--- |
| `dialog.accept(value?)` | Click "OK" — for a `prompt`, optionally pass the text to enter |
| `dialog.dismiss()` | Click "Cancel" or "Close" |
| `dialog.message()` | Read the dialog's text (e.g. to assert it) |
| `dialog.type()` | Which dialog kind: `'alert'`, `'confirm'`, `'prompt'`, `'beforeunload'` |
| `dialog.defaultValue()` | The pre-filled value of a `prompt` field |
| `dialog.accept()` / `dismiss()` | Must be called **exactly once**; the representational dialog is released only then |

> [!WARNING]
> **A dialog is a one-shot object.** Once you call `accept()` or `dismiss()`, it cannot be reused. If the same handler is registered globally, give it branching logic per `dialog.type()` (e.g. accept `confirm`s but dismiss `beforeunload`s) — don't assume every dialog deserves the same answer.

```javascript
// One handler, different behaviour per dialog kind
page.on('dialog', async (dialog) => {
  if (dialog.type() === 'confirm') {
    await dialog.accept();      // click OK on confirmations
  } else {
    await dialog.dismiss();     // dismiss alerts, prompts, beforeunload
  }
});
```

**For slow dialogs, wait for the event instead of the handler.** The `page.on('dialog', ...)` callback fires the moment the dialog opens, so if it appears slowly, your code can race ahead. Awaiting the `dialog` event via `page.waitForEvent('dialog')` makes Playwright **pause until the dialog actually appears**, then hands you the `Dialog` object to act on:

```javascript
// Pause until the dialog shows up (waits for it, no race with slow UI)
const [dialog] = await Promise.all([
  page.waitForEvent('dialog'),              // waits for the dialog to open
  page.getByRole('button', { name: 'Delete' }).click(), // triggers it
]);

console.log(dialog.message());   // inspect before responding
await dialog.accept();           // respond after it has truly appeared
```

Wrapping the trigger and the `waitForEvent` in `Promise.all` is the safe pattern: it lets the click run and waits for the dialog in parallel, then you act on the dialog once it's guaranteed to exist.

> [!TIP]
> **Rule of thumb:** use `page.on('dialog', handler)` when you want every dialog globally handled (auto-accept/dismiss, or log them all). Use `await page.waitForEvent('dialog')` when you need the dialog's content or a precise, slow-appearing instance — pause first, then respond.

[↑ Back to Table of Contents](#table-of-contents)

***

## 4. Element Interaction

**Most user actions are methods on locators**, making tests expressive and reliable. Playwright auto-waits for the element to be actionable before acting.

| Action | Method | Use for |
| :--- | :--- | :--- |
| Click | `.click()` | Buttons, links, any clickable element |
| Fill | `.fill()` | Text inputs — sets the value directly |
| Type keystrokes | `.pressSequentially()` | Simulating real keystrokes, one key event at a time |
| Check / Uncheck | `.check()` / `.uncheck()` | Checkboxes and radio buttons |
| Select | `.selectOption()` | `<select>` dropdowns |
| Hover | `.hover()` | Revealing tooltips or menus |
| Focus / Blur | `.focus()` / `.blur()` | Programmatic focus changes (useful while debugging) |
| Press keys | `.press()` | Keyboard shortcuts and special keys |
| Drag & drop | `.dragTo()` | Dragging an element onto a target |

```javascript
// Clicking
await page.getByRole('button', { name: 'Submit' }).click();
await page.locator('.my-link').click();

// Filling inputs
await page.getByLabel('Email').fill('user@example.com');
await page.locator('input[name="username"]').fill('myUser');

// Typing keystrokes (real key events)
await page.getByPlaceholder('Search').pressSequentially('Playwright');

// Checking / unchecking
await page.getByLabel('Accept Terms').check();
await page.getByLabel('Subscribe').uncheck();

// Selecting options
await page.getByLabel('Country').selectOption('US');

// Hovering
await page.getByText('More Info').hover();

// Focusing and blurring
await page.getByLabel('Email').focus();
await page.getByLabel('Email').blur();

// Pressing keys
await page.getByLabel('Search').press('Enter');
await page.locator('body').press('Control+A');

// Dragging and dropping
await page.locator('#item').dragTo(page.locator('#dropzone'));
```

> [!IMPORTANT]
> **`fill()` vs `pressSequentially()`.** `fill()` sets the input value in one shot — fast, and it clears existing content first. `pressSequentially()` fires real per-key events, which matters when the app reacts to each keystroke (autocomplete, character counters, keydown handlers). The old `type()` method is deprecated: use `fill()` for plain input, `pressSequentially()` for keystroke simulation.

[↑ Back to Table of Contents](#table-of-contents)

***

## 5. Web-First Assertions

**Playwright's `expect` API is "web-first": assertions automatically wait for the expected condition before proceeding.** Instead of sleeping or polling, you state the end state and Playwright retries until it holds or the timeout expires.

### 5.1 Common Assertions

```javascript
// Visibility
await expect(page.getByText('Welcome')).toBeVisible();
await expect(page.getByText('Loading')).not.toBeVisible();

// Text content
await expect(page.getByRole('heading')).toHaveText('Dashboard'); // Exact match
await expect(page.getByLabel('Error')).toContainText('Invalid'); // Substring match

// Attribute value
await expect(page.getByLabel('Email')).toHaveAttribute('type', 'email');

// Input value
await expect(page.getByLabel('Email')).toHaveValue('user@example.com');

// Page title and URL
await expect(page).toHaveTitle(/Playwright/);
await expect(page).toHaveURL('https://playwright.dev/');

// State
await expect(page.getByLabel('Accept Terms')).toBeChecked();
await expect(page.getByLabel('Submit')).toBeEnabled();
await expect(page.getByLabel('Username')).toBeEditable();

// Count
await expect(page.locator('.notification')).toHaveCount(3);
```

### 5.2 Auto-Retrying vs Non-Retrying

| Assertion type | Retries? | Purpose |
| :--- | :--- | :--- |
| **Auto-retrying (web-first)** | ✅ Yes, until timeout | Checking page state: visibility, text, value, URL, count |
| **Non-retrying** | ❌ No, immediate | Standard code checks: collections, truthiness, equality |

> [!IMPORTANT]
> **Don't conflate the two families.** `toBeVisible()` retries because the page may still be rendering; `toEqual()` fails instantly because it's a plain value check. Using a non-retrying matcher on page state is the classic source of flaky tests — the element simply hasn't updated yet.

### 5.3 Generic Matchers

For checks that don't involve the page, `expect` also ships standard matchers:

```javascript
expect([1, 2, 3]).toContain(2);
expect(result).toBeTruthy();
```

> [!NOTE]
> **Chain `.not` for negative assertions** — `await expect(locator).not.toBeVisible()` is the idiomatic way to assert something is absent or hidden.

[↑ Back to Table of Contents](#table-of-contents)
