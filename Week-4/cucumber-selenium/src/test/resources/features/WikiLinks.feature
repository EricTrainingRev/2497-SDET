# Cucumber files support tagging. Tags will cascade down to any child resources of the feature file. So for instance, any
# tag applied to the Feature will also be applied to the scenarios of the feature.
@FeatureOne @Epic1
Feature: Wikipedia supports reading articles in many languages

  @Language @Requirement2
  Scenario Outline: Users can read articles in their preferred language
    Given user is on the landing page
    When  user clicks "<language>" link
    Then  user should be sent to the "<title>" page

  @parameterized
  Examples:
    |language|title|
    |English |Wikipedia, the free encyclopedia|
    |Spanish |Wikipedia, la enciclopedia libre|
    |bad click|title does not matter          |
    |does not change page| title does not matter|