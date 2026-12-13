Feature: Common steps

  Scenario: Wait for a specified duration
    When I wait for 1 seconds
    When I store "admin" as "username"
    And I retrieve the value stored as "username"
    And I verify the retrieved value is "admin"