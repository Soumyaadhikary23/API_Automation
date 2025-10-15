Feature: Get All Addresses API

  As a logged-in Eatsure customer
  I want to fetch all my saved delivery addresses
  So that I can select one for placing an order

  #------------------ Positive Test Case ------------------#
  @GetAllAddresses
  Scenario: Fetch all saved addresses successfully
    Given the user has a valid "darthvader" token
    When the user calls api "GetAllAddressesAPI" API with "GET" request
    Then the API call is successful with status code 200
    And the response contains a list of saved addresses

  #------------------ Negative Test Cases ------------------#
  @GetAllAddresses_Negative
  Scenario: Fetch all saved addresses with invalid token
    Given the user has an invalid "darthvader" token
    When the user calls api "GetAllAddressesAPI" API with "GET" request
    Then the API call fails with status code 401
    And the response contains error "message" "Unfortunately some issues with this version. REINSTALL and use coupon: NEWAPP to get 50% cashback :) JsonWebTokenError"

  Scenario: Fetch all saved addresses with missing token
    Given the user does not provide a "darthvader" token
    When the user calls api "GetAllAddressesAPI" API with "GET" request
    Then the API call fails with status code 401
    And the response contains error "message" "Invalid/Missing auth token/client os"

  Scenario: Fetch all saved addresses with invalid client_os
    Given the user provides an invalid client_os "client_os"
    When the user calls api "GetAllAddressesAPI" API with "GET" request
    Then the API call fails with status code 401
    And the response contains error "message" "Invalid token for this os header"
