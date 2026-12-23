Feature: Booking navigation

  Scenario: A guest opens the booking section from the homepage
    Given I am on the hotel homepage
    When I select Book now
    Then I should be taken to the booking section
