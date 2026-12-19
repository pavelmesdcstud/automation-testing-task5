Feature: Admin login

  @smoke @TC-1
  Scenario: TC-1 - Login works with valid credentials
    Given I am on the admin login page
    When I log in with username "admin" and password "password"
    Then I should see the Rooms administration page
