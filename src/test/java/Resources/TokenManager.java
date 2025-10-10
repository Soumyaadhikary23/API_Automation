package Resources;



import StepDefinations.loginwithOTP_Stepdefination;

    public class TokenManager {

        private static String token;

        // Lazy initialization: generate only once
        public static String getToken() throws Exception {
            if (token == null) {
                token = generateNewToken();
            }
            return token;
        }

        // Force refresh if needed
        public static String refreshToken() throws Exception {
            token = generateNewToken();
            return token;
        }

        private static String generateNewToken() throws Exception {
            loginwithOTP_Stepdefination steps = new loginwithOTP_Stepdefination();

            // 1. Generate OTP
            steps.generateOTPPayloadWith("8240334514", "sms");
            steps.userCallSAPIWithHttpRequest("GenerateOTPAPI", "POST");
            steps.theApiCallIsSuccessWithStatusCode(200);

            // 2. Get OTP from DB/OTP API
            steps.verifyTheOtpFromTheApi("GetOTP");
            steps.theApiCallIsSuccessWithStatusCode(200);

            // 3. Verify OTP (no need to call verifyTheOtpFromTheApi again!)
            steps.verifyOtpPayload();
            steps.userCallSAPIWithHttpRequest("VerifyOTPAPI", "POST");
            steps.theApiCallIsSuccessWithStatusCode(200);

            // 4. Extract token
            steps.getThe("customer.access_token");

            return loginwithOTP_Stepdefination.token;
        }

    }


