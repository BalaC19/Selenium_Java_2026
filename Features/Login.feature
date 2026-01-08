Feature: Login Features 
Scenario: Successful login with valid credentials
	When the user enters a valid username and password
    And clicks the login button
    Then the user should be redirected to the dashboard
    And a welcome message should be displayed

    