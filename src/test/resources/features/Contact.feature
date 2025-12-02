Feature: Contact Page Submission

  Scenario Outline: Submit Feedback with Pakistani Data
    Given I am on the Jupiter Toys Contact page
    When I populate the form using data from Excel row <RowIndex>
    And I click the Submit button
    Then I should see a success message "Thanks"

    Examples:
      | RowIndex |
      | 1        |
      | 2        |
      | 3        |
      | 4        |