Feature: Defect coverage for the Task #2 bug report
  Background:
    Given I am on the hotel homepage

  Scenario: Bug-1 - check-in date picker must not accept past dates
    When I try to select a past date as the check-in date
    Then the past check-in date should not be accepted

  Scenario: Bug-2 - footer "Rooms" quick link must navigate to the rooms section
    When I click the footer "Rooms" quick link
    Then I should be taken to the "rooms" section

  Scenario: Bug-2 - footer "Booking" quick link must navigate to the booking section
    When I click the footer "Booking" quick link
    Then I should be taken to the "booking" section
