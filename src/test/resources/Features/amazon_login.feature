Feature: Amazon Login

Scenario: Login with invalid credentials
Given user navigates to Amazon homepage
When user clicks on sign in button
And user enters email "test@test.com"
And clicks continue
And enter password "wrongpass"
And clicks signin
Then error message should be displayed