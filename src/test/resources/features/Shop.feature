Feature: Shopping Cart Functionality

  Background:
    Given I am on the Jupiter Toys Shop page

  Scenario Outline: Buy items and verify subtotal logic
    When I buy <Quantity> of "<Product>"
    And I click the Cart menu
    Then the cart should contain "<Product>"
    And the subtotal for "<Product>" should be correct based on price and quantity

    Examples:
      | Product       | Quantity |
      | Stuffed Frog  | 2        |
      | Fluffy Bunny  | 3        |
      | Valentine Bear| 1        |