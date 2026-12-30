import type { SearchTestData } from "./interfaces.js";


export const searchTestData: SearchTestData[] = [
    {
        input:"puppy",
        expectedTitle:"Puppy - Wikipedia"
    },
    {
        input:"apple",
        // typo in Apple is to show trace
        expectedTitle:"Appple - Wikipedia"
    }
]
