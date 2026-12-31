// Simple, self-contained examples of making + validating HTTP requests,
// using JSONPlaceholder (https://jsonplaceholder.typicode.com) as the endpoint.
// Run:  npx playwright test api-showcase
import { test, expect } from '@playwright/test';

const BASE = 'https://jsonplaceholder.typicode.com';

// ---------------------------------------------------------------------------
// 1. GET — fetch a list and validate the shape.
// ---------------------------------------------------------------------------
test('GET /posts returns 100 posts', async ({ request }) => {
  const res = await request.get(`${BASE}/posts`);

  expect(res.ok()).toBeTruthy();
  expect(res.status()).toBe(200);

  const posts = await res.json();
  expect(Array.isArray(posts)).toBe(true);
  expect(posts).toHaveLength(100);          // JSONPlaceholder ships exactly 100 posts
  expect(posts[0]).toMatchObject({
    userId: expect.any(Number),
    id: 1,
    title: expect.any(String),
    body: expect.any(String),
  });
});

// ---------------------------------------------------------------------------
// 2. GET — fetch a single resource and check specific values.
// ---------------------------------------------------------------------------
test('GET /posts/1 returns the known first post', async ({ request }) => {
  const res = await request.get(`${BASE}/posts/1`);

  const post = await res.json();
  expect(post.id).toBe(1);
  expect(post.title).toBe('sunt aut facere repellat provident occaecati excepturi optio reprehenderit');
  expect(post.userId).toBe(1);
});

// ---------------------------------------------------------------------------
// 3. GET — a 404 when the resource doesn't exist.
// ---------------------------------------------------------------------------
test('GET /posts/999999 returns 404 and ok() is false', async ({ request }) => {
  const res = await request.get(`${BASE}/posts/999999`);

  expect(res.status()).toBe(404);
  expect(res.ok()).toBeFalsy();
});

// ---------------------------------------------------------------------------
// 4. POST — create a resource with a JSON body.
// ---------------------------------------------------------------------------
test('POST /posts creates a resource', async ({ request }) => {
  const res = await request.post(`${BASE}/posts`, {
    data: { title: 'My post', body: 'Body text', userId: 1 },
  });

  expect(res.status()).toBe(201);           // created
  const created = await res.json();
  expect(created.title).toBe('My post');
  expect(created.id).toBeTruthy();          // JSONPlaceholder echoes a fake id
});

// ---------------------------------------------------------------------------
// 5. Query params — filter results.
// ---------------------------------------------------------------------------
test('GET /posts with params filters to userId=1', async ({ request }) => {
  const res = await request.get(`${BASE}/posts`, { params: { userId: 1 } });

  const posts = await res.json();
  expect(posts).toHaveLength(10);           // userId=1 owns 10 posts
  expect(posts.every((p: any) => p.userId === 1)).toBe(true);
});

// ---------------------------------------------------------------------------
// 6. Content-Type — make sure you're talking JSON.
// ---------------------------------------------------------------------------
test('response is application/json', async ({ request }) => {
  const res = await request.get(`${BASE}/posts/1`);
  expect(res.headers()['content-type']).toContain('application/json');
});

// ---------------------------------------------------------------------------
// 7. Mocking — stub an HTTP call and confirm the page gets the stub, not the
//    real network response.
// ---------------------------------------------------------------------------
test('mock an API call from inside the page', async ({ page }) => {
  // Intercept every /posts request and return a canned response.
  // Note how it is the page fixture that configures this, not the APIRequestContext
  await page.route('**/posts', async route => {
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify([{ id: 1, title: 'Mocked title', userId: 1 }]),
    });
  });

  // Have the page perform the call. Because the route intercepted it, the
  // fixture sees the mocked body back — it never touched the network.
  const titles = await page.evaluate(async () => {
    const res = await fetch('https://jsonplaceholder.typicode.com/posts');
    const posts = await res.json();
    return posts.map((p: any) => p.title);
  });

  expect(titles).toEqual(['Mocked title']);
});
