Feature: TyMe Member Login with OTP Authentication

  Scenario: Verify successful login for TyMe member using OTP
    Given I launch the application URL
    Then I should land on the role selection page
    When I choose the TyMe member tile
    And I tap on the Login button
    Then the Login page should be displayed
    When I enter a valid email address as "kirthiga.g+pre1@spritle.com"
    And I enter a valid password as "Password@123"
    And I tap on the Login button from login page
    Then I should land on the Authentication page
    When I enter the 6 digit OTP "123456"
    And I tap on the Verify button
    Then I should land on the dashboard