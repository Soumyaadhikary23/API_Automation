Feature: Get Customer All Details API

  As a logged-in Eatsure customer
  I want to fetch all my customer details including addresses
  So that I can view my complete profile information

  #------------------ Positive Test Case ------------------#
  @GetCustomerAllDetails
  Scenario: Fetch customer all details successfully
    Given the user has a valid "darthvader" token for customer details
    When the user calls api "GetCustomerAllDetails" API with "GET" request
    Then the API call is successful with status code 200
    And the response contains customer details with "customer_id"
    And the response contains customer "name"
    And the response contains customer "phone_number"
    And the response contains customer "location" array

  #------------------ Negative Test Cases ------------------#
  @GetCustomerAllDetails_Negative
  Scenario: Fetch customer details with invalid token
    Given the user has an invalid "darthvader" token for customer details
    When the user calls api "GetCustomerAllDetails" API with "GET" request
    Then the API call fails with status code 401
    And the response contains error "message" "Unfortunately some issues with this version. REINSTALL and use coupon: NEWAPP to get 50% cashback :) JsonWebTokenError"

  Scenario: Fetch customer details with missing token
    Given the user does not provide a "darthvader" token for customer details
    When the user calls api "GetCustomerAllDetails" API with "GET" request
    Then the API call fails with status code 401
    And the response contains error "message" "Invalid/Missing auth token/client os"

  Scenario: Fetch customer details with invalid client_os
    Given the user provides an invalid client_os for customer details
    When the user calls api "GetCustomerAllDetails" API with "GET" request
    Then the API call fails with status code 401
    And the response contains error "message" "Invalid token for this os header"
