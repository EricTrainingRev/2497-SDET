/*
    test and expect are provided by Playwright and will be the core building blocks you use for building tests in Playwright.

    The test function takes in two arguments:
    - test name as a string
    - async callback function that holds the code executed during your test
*/
import { test, expect } from '@playwright/test';

test(
  // the string here is the title
  'has title', 
  // this async callback function is the content of the test
  // note the unpacked page reference: 
  async ({ page }) => {
    /*
      The page object is how you actually interact with the web page in Playwright. Opening a page, interacting with resources,
      etc, are all done through the page. Note that any interaction with the page requires awaiting the results, since all the interactions
      are async functions
    */
    await page.goto('https://playwright.dev/');

    // Expect a title "to contain" a substring.
    // expect is the Playwright version of JUnit5's Assertions class. It can be used for both web based and code based assertions
    await expect(page).toHaveTitle(/Playwright/);
    // you can make non-web based assertions. These are NOT awaited
    expect(5 + 5).toEqual(10);
});

test('get started link', async ({ page }) => {
  await page.goto('https://playwright.dev/');

  /*
    In Playwright when you need to interact with the page you don't directly create references to elements on the page:
    instead your create Locator objects. These locator objects expose the action methods that allow you to tell Playwright what
    needs to be done, then Playwright handles the finding and executing of those actions. The benefit of this is you don't have to 
    worry about "Stale" elements: Playwright re-finds elements every time you perform an action on them

    the various get methods return Locator objects, which expose actions like "click" below. Calling the interaction tells Playwright to
    find the element based on the get information provided, then perform the given action. 
  */

  // Click the get started link.
  // note we set a custom timeout for the click action
  // note the method used is getByRole: this is Playwright's preferred way of locating elements, but it does provide
  // other locator options, like id, class, css, xpath, etc.
  await page.getByRole('link', { name: 'Get started' }).click({timeout:3000});

  // Expects page to have a heading with the name of Installation.
  await expect(page.getByRole('heading', { name: 'Installation' })).toBeVisible();
});

test(
  "This test fails",
  async () => {
    throw Error("Failing on purpose");
  }
);

// example of what is happening in the unpacking above
// const myObj = {
//   firstProperty: "The first property",
//   secondProperty: "The second property"
// }
// const { firstProperty } = myObj;
// console.log(firstProperty);