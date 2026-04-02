Feature: Capstone Project Discovery Search

  Scenario: Searching for a project by title
    Given the capstone discovery service is loaded
    When I search for "Traffic"
    Then I should see at least 1 result
    And the title should contain "Traffic"

  Scenario: Searching for a non-existent project
    Given the capstone discovery service is loaded
    When I search for "NonExistentProject"
    Then I should see 0 results

  Scenario: Searching for a project by author
    Given the capstone discovery service is loaded
    When I search for "Jane Doe"
    Then I should see 1 result
    And the author should be "Jane Doe"
