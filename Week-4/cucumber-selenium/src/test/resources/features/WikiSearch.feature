@Epic2
Feature: Wikipedia supports searching for articles

  Scenario: Users can look up specific articles
    Given user is on the landing page
    When  user looks up puppy
    Then  user should be sent to the puppy page