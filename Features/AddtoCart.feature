
Feature: Add to Cart feature
  I want to use this template for testing add to cart feature.

  Scenario: Verify Add to Cart, checkout and place order Feature
    Given User access essence application
    When User click on add to cart
    Then check out button is displayed
    When User click on check out button
    When user add billing address details
    And click place order button
    And close browser
