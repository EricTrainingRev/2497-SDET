import { test, expect } from "@playwright/test";

test(
    "You have lots of navigation and interaction options on the page",
    async ({page}) => {
        // use the "goto" method to navigate to a webpage
        await page.goto("https://www.wikipedia.org/");

        /*
            Playwright organizes the actions you can perform on a page via Locators. Locators are instructions for Playwright to find elements, and these
            Locator objects provide an API for interacting with elements on the page. The benefit of this is you don't have to worry about stale elements since
            you are saving directions, not element references
        */

        // getByRole simply returns a Locator, no need to await anything yet
        const linkLocator = page.getByRole("link");
        // the all method returns a locator for each element that matches an original locator. This does actually scan the page, so the all method must be awaited
        const allLinkLocators = await linkLocator.all();
        console.log(allLinkLocators.length);

        // typically you need to provide more detail than just the role of the element you want to target. As a second argument you can provide an object with the details
        // needed to locate your specific element
        const englishLinkLocator = page.getByRole("link", {name:"English 7,275,000+ articles"});
        const shouldBeOneLocator = await englishLinkLocator.all();
        console.log(shouldBeOneLocator.length);

        // Playwright gives you selectors options you are already familiar with from Selenium: the API for this is to call "locator". This method takes in a css or
        // xpath value, and it can auto detect which you provide
        const spanishLinkLocator = page.locator("#js-link-box-es")
        const text = await spanishLinkLocator.textContent();
        console.log(text);

        // Playwright gives you the ability to perform all your typical actions in the browser through your locators
        await spanishLinkLocator.click();
        console.log(await page.title());

        const inputLocator = page.getByRole("searchbox", {name: "Buscar en Wikipedia"});
        await inputLocator.fill("puppy");
        // await inputLocator.pressSequentially("puppy"); use this option if you need to track key strokes in your test

        await page.getByRole("button", {name:"Buscar"}).click();

        await expect(page).toHaveTitle("Puppy - Wikipedia, la enciclopedia libre");

    }
);