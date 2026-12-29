# Playwright: API Testing & Mocking

## Table of Contents

* [1. APIRequestContext](#1-apirequestcontext)
* [2. Request Options](#2-request-options)
* [3. Reading Responses](#3-reading-responses)
* [4. Intercepting Requests](#4-intercepting-requests)
* [5. Mocking & Conditional Mocking](#5-mocking--conditional-mocking)
* [6. Glob Patterns in page.route](#6-glob-patterns-in-pageroute)

***

## 1. APIRequestContext

**Playwright's `request` fixture makes HTTP requests directly from your tests** — useful for setup, teardown, or validating backend APIs alongside UI tests.

```javascript
import { test, expect } from '@playwright/test';

test('make a GET request', async ({ request }) => {
  const response = await request.get('https://api.example.com/users/1');
  expect(response.ok()).toBeTruthy();
});
```

> [!NOTE]
> **Use API requests to speed up test setup.** Pre-populating data or cleaning up via HTTP is far faster than driving the same flow through the UI — reserve UI automation for what it's actually testing.

[↑ Back to Table of Contents](#table-of-contents)

***

## 2. Request Options

**Requests can be customized with method, headers, body, and query parameters.**

| Option | Sends | Use for |
| :--- | :--- | :--- |
| `data` | JSON payload | POST/PUT bodies |
| `form` | Form-encoded data | Traditional form submissions |
| `headers` | Custom headers | Auth tokens, content types |
| `params` | Query parameters | Search, filtering, pagination |

```javascript
// POST with JSON body and custom headers
const response = await request.post('https://api.example.com/login', {
  data: { username: 'user', password: 'pass' },
  headers: { 'Authorization': 'Bearer token', 'Content-Type': 'application/json' },
});

// PUT with form data
const response2 = await request.put('https://api.example.com/profile', {
  form: { name: 'Alice', age: 30 }
});

// GET with query parameters
const response3 = await request.get('https://api.example.com/search', {
  params: { q: 'playwright', page: 2 }
});
```

[↑ Back to Table of Contents](#table-of-contents)

***

## 3. Reading Responses

**Inspect the response status, headers, and body** to validate what the backend returned.

```javascript
const response = await request.get('https://api.example.com/data');
expect(response.status()).toBe(200);

const json = await response.json(); // Parse JSON response
expect(json.id).toBe(1);

const text = await response.text(); // Get raw text
const headers = response.headers(); // Get response headers
```

> [!TIP]
> **`response.ok()` is a quick status check** — it's `true` for any 2xx status. Use `response.status()` when you need to assert a specific code (e.g. `404` for a missing resource).

[↑ Back to Table of Contents](#table-of-contents)

***

## 4. Intercepting Requests

**`page.route()` intercepts network requests during a test** — mocking API responses, simulating error conditions, or controlling the data the app sees without a real backend.

```mermaid
flowchart LR
    A[Page requests URL] --> B{Pattern matches?}
    B -- no --> C[Request proceeds to network]
    B -- yes --> D[Route handler runs]
    D --> E[route.fulfill]
    D --> F[route.continue]
    D --> G[route.abort]
```

| Step | What happens |
| :--- | :--- |
| **Page requests URL** | The browser asks for a resource. |
| **Pattern matches?** | Playwright checks the URL against the route's glob or RegExp. |
| **Request proceeds** | Non-matching requests go to the network untouched. |
| **Route handler runs** | Your callback decides what to do. |
| **`route.fulfill`** | Responds with a mocked status/body. |
| **`route.continue`** | Lets the original request go through. |
| **`route.abort`** | Fails the request (e.g. to test offline behavior). |

[↑ Back to Table of Contents](#table-of-contents)

***

## 5. Mocking & Conditional Mocking

**Mocking replaces a real API response with data you control** — perfect for testing UI behavior without depending on a live backend.

```javascript
import { test, expect } from '@playwright/test';

test('mock API response', async ({ page }) => {
  await page.route('**/api/todos', async route => {
    const mockData = [{ id: 1, title: 'Learn Playwright', completed: false }];
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify(mockData),
    });
  });

  await page.goto('https://example.com');
  // Verify UI reflects mocked data
  await expect(page.locator('.todo-item')).toHaveText('Learn Playwright');
});
```

**Conditional mocking** inspects the request and decides whether to mock or pass it through — for example, mocking only when a query parameter matches:

```javascript
test('conditional mocking', async ({ page }) => {
  await page.route('**/api/todos', async route => {
    const url = route.request().url();
    if (url.includes('user=test')) {
      await route.fulfill({
        status: 200,
        contentType: 'application/json',
        body: JSON.stringify([{ id: 99, title: 'Test User Todo', completed: true }]),
      });
    } else {
      await route.continue(); // Let the request go through normally
    }
  });

  await page.goto('https://example.com?user=test');
  await expect(page.locator('.todo-item')).toHaveText('Test User Todo');
});
```

> [!NOTE]
> **`route.fulfill()` provides a mocked response; `route.continue()` lets the original request proceed.** This combination is great for testing offline scenarios, error handling, or custom data flows.

[↑ Back to Table of Contents](#table-of-contents)

***

## 6. Glob Patterns in page.route

**Route patterns use glob syntax with Playwright-specific rules.** `*` matches any sequence of characters except `/`; `**` matches any sequence including `/`.

| Pattern | Matches | Notes |
| :--- | :--- | :--- |
| `**/api/todos` | `/api/todos` at any depth | `**` crosses `/` |
| `**/*.png` | Any `.png` at any depth | `*` cannot cross `/` |
| `**/api/**` | Anything under `/api/` | Needs a trailing segment (`/api` alone doesn't match) |
| `**/*.json` | Any `.json` at any depth | `*.json` alone never matches a path URL |
| `**/file{1,2}.txt` | `file1.txt`, `file2.txt` | `{a,b}` alternation |
| RegExp | Full control | e.g. `/\/api\/todos\?user=test/` |

```javascript
await page.route('**/api/todos', handler);      // any /api/todos at any depth
await page.route('**/*.png', handler);          // any .png at any depth
await page.route('**/api/**', handler);         // anything under /api/
await page.route('**/*.json', handler);         // any .json at any depth
await page.route('**/file{1,2}.txt', handler);  // file1.txt or file2.txt
await page.route(/\/api\/todos\?user=test/, handler); // RegExp for full control
```

> [!WARNING]
> **`?` and `[abc]` are NOT wildcards in Playwright globs — they match literally.** A pattern like `**/a?c` matches a URL containing a literal `?`, not `/abc`. Use `*` for single-segment wildcards and `{a,b}` for alternation; reach for a RegExp when you need character classes.

> [!NOTE]
> **When several patterns match the same URL, the last registered route wins.** Register the most specific route last if you need it to take precedence.

[↑ Back to Table of Contents](#table-of-contents)
