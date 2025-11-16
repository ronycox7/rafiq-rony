@Smoke @Function @Regression    
Feature: Login function test 
description: login should pass with valid credential 
Background:
Given Open any browser
And Go to application with link


@Positive @SB-10 
Scenario: login should pass with correct credential

When Put valid user
And Put valid password
And Click login button
Then Login should pass & logout button should there 

@Negative @SB-11 
Scenario: login should fail with invalid credential

When Put invalid user
And Put invalid password
And Click login button
Then Login should fail with no logout button should be there 

@Negative @SB-12 
Scenario: login should fail with empty user & empty password 

When Put empty user
And Put empty password
And Click login button
Then Login should fail with no logout button should be there 

@Negative @SB-13 
Scenario: login should fail with empty user & valid password 

When Put empty user
And Put valid password
And Click login button
Then Login should fail with no logout button should be there 

@Negative @SB-14
Scenario: login should fail with valid user & empty password 

When Put valid user
And Put empty password
And Click login button
Then Login should fail with no logout button should be there 

@Negative @SB-15
Scenario: login should fail with invalid user & valid password 

When Put invalid user
And Put valid password
And Click login button
Then Login should fail with no logout button should be there 


@Negative @SB-16
Scenario: login should fail with valid user & invalid password 

When Put valid user
And Put invalid password
And Click login button
Then Login should fail with no logout button should be there 







