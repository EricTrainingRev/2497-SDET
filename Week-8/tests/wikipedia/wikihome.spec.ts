import { searchTestData } from "./data/test-inputs.js";
import { wikiTest } from "./data/wiki-fixtures.js";
import { expect } from "@playwright/test";

wikiTest.describe("WikiHome Tests", ()=>{

    wikiTest.beforeEach( async ({wikiHome}) => {
        await wikiHome.openWikipediaHomePage();
    });

    wikiTest("Users can navigate to the English homepage", async ({wikiHome, page}) => {
        await wikiHome.clickEnglishLink();
        await expect(page).toHaveTitle("Wikipedia, the free encyclopedia");
    });


    searchTestData.forEach(
        (searchTestData) => {
            const { input, expectedTitle } = searchTestData;
            wikiTest(
                `Users can read articles about ${input}`, 
                async ({wikiHome, page}) => {
                    await wikiHome.enterSearchText(input);
                    await wikiHome.clickSearchButton();
                    await expect(page).toHaveTitle(expectedTitle);
                }
            );
        }
    );
});