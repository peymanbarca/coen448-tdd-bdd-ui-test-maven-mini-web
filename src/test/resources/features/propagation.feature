Feature: Capstone Project Propagation Proof

  Scenario: Verifying project location in the web interface
    Given the project "1" exists in the registry
    When I enter "1" into the search interface
    Then the browser should display location "Building A - Lab 101"
