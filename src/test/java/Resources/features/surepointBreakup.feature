@surepoints
Feature: SurePoints Breakup API
  As a customer
  I want to view the breakup of my SurePoints
  So that I can understand how my points are being used

  Background:
    Given I am an authenticated user
    And I have a valid access token

  @smoke @surepoints-breakup
  Scenario: Get SurePoints breakup for an order
    When I send a GET request to "/api/v1/surepoints/breakup" with the following query parameters
      | order_id | 12345 |
    Then the response status code should be 200
    And the response should contain the following fields
      | is_auto_applied_coupon_removal |
      | brands                         |
      | shipments                      |
      | charge_details                 |
      | client_os                      |
      | country_code                   |
      | credit_balance                 |
      | customer_id                    |
      | is_freebie_enabled             |
      | store_id                       |
    And the response should have a valid charge details structure
    And the response should have a valid brands array
    And the response should have a valid shipments array

  @surepoints-breakup @negative
  Scenario: Get SurePoints breakup with invalid order ID
    When I send a GET request to "/api/v1/surepoints/breakup" with the following query parameters
      | order_id | invalid_order |
    Then the response status code should be 400
    And the response should contain error message "Invalid order ID"

  @surepoints-breakup @negative
  Scenario: Get SurePoints breakup without authentication
    Given I am not authenticated
    When I send a GET request to "/api/v1/surepoints/breakup" with the following query parameters
      | order_id | 12345 |
    Then the response status code should be 401
    And the response should contain error message "Unauthorized"

  @surepoints-breakup
  Scenario Outline: Verify SurePoints calculation for different order amounts
    When I send a GET request to "/api/v1/surepoints/breakup" with the following query parameters
      | order_id | <order_id> |
    Then the response status code should be 200
    And the charge_details.sure_points_applied_value should be <expected_points> points
    And the charge_details.net_amount should be <expected_net_amount>

    Examples:
      | order_id | expected_points | expected_net_amount |
      | 1001     | 50              | 1000.00            |
      | 1002     | 25              | 500.00             |
      | 1003     | 0               | 100.00             |

  @surepoints-breakup
  Scenario: Verify brand-specific credit usage
    Given I have a brand-specific credit of 100 points
    When I send a GET request to "/api/v1/surepoints/breakup" with the following query parameters
      | order_id | 12345 |
    Then the response status code should be 200
    And the brand_specific_credit_used should be 100
    And the credit_balance should be reduced by 100 points

  @surepoints-breakup
  Scenario: Verify freebie eligibility
    Given I am eligible for a freebie
    When I send a GET request to "/api/v1/surepoints/breakup" with the following query parameters
      | order_id | 12345 |
    Then the response status code should be 200
    And is_freebie_enabled should be true
    And the charge_details.net_amount should reflect freebie discount

  @surepoints-breakup @edge-case
  Scenario: Verify behavior when no SurePoints are available
    Given I have 0 SurePoints balance
    When I send a GET request to "/api/v1/surepoints/breakup" with the following query parameters
      | order_id | 12345 |
    Then the response status code should be 200
    And sure_points_applied_value should be 0
    And the charge_details.net_amount should be equal to the order total
