package StepDefinations;

import Resources.TokenManager;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;

import static Resources.Utils.getGlobalValue;

public class Hooks {


    @Before(order = 0)
    public  void ensureTokenGenerated() throws Exception {
        String token = TokenManager.getToken();
        System.out.println("Token available before scenario: " + token);
    }

    // Run only before scenarios tagged with @VerifyOTP_Negative
    @Before("@VerifyOTP_Negative")
    public void beforeNegativeOTP() throws Exception {
        loginwithOTP_Stepdefination ls = new loginwithOTP_Stepdefination();
        ls.generateOTPPayloadWith(getGlobalValue("mobile_number"), "sms");
        ls.userCallSAPIWithHttpRequest("GenerateOTPAPI", "POST");
    }
}
