Feature: Identify Upcoming Honda Bikes
  Scenario: Display Honda upcoming bikes under 4 Lakhs
    Given User launches ZigWheels website
    When user clicks on "NEW BIKES"
    And user select on "Upcoming Bikes"
    And user select on manufacturer "Honda"
    Then List of upcoming Honda bikes should be displayed
    And User should capture bike_name, price,expected launch date and price less than 4 lakh