Feature: Validating login otp API

  @GenerateOTP
  Scenario Outline: Verify OTP successfully generate using generate OTP
    Given Generate OTP payload with "<phone_number>" "<Communication_channel>"
    When user call's "GenerateOTPAPI" API with "POST" http request
    Then the api call is success with status code 200
    And "message" in response body is "Success"
    And "status_code" in response body is "1"
    And Verify the otp from the "GetOTP" Api

    Examples:
      | phone_number  | Communication_channel |
      | mobile_number | sms                   |

  @VerifyOTP
  Scenario: Verify the login with  OTP successfully
    Given verify otp payload
    When user call's "VerifyOTPAPI" API with "POST" http request
    Then the api call is success with status code 200
    And get the "access token"
