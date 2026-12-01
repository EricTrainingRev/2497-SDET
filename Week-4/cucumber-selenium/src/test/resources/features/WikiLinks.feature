Feature: Wikipedia supports reading articles in many languages

  Scenario Outline: Users can read articles in their preferred language
    Given user is on the landing page
    When  user clicks "<language>" link
    Then  user should be sent to the "<title>" page

  Examples:
    |language|title|
    |English |Wikipedia, the free encyclopedia|
    |Spanish |Wikipedia, la enciclopedia libre|
    |bad click|title does not matter          |
    |does not change page| title does not matter|