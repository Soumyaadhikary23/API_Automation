package Resources;

import pojo.GenerateOTP;
import pojo.VerifyOTP;

import java.io.IOException;

import static Resources.Utils.getGlobalValue;

public class TestDataBuild {

    public GenerateOTP GenerateOTPPayload(String number,String channel){
        GenerateOTP go = new GenerateOTP();

        // set value
        go.setPhone_number(number);
        go.setCountry_code("IND");
        go.setCommunication_channel(channel);
        go.setIs_new_customer(false);
        go.setDialing_code("91");

        return go;
    }

    public VerifyOTP VerifyOTPPayload(String otp) throws IOException {
        VerifyOTP vo = new VerifyOTP();
        vo.setDevice_id(getGlobalValue("deviceid"));
        vo.setOtp(otp);
        vo.setBrand_id("134");
        vo.setClient_source("13");
        vo.setDialing_code("91");
        vo.setPhone_number("8240334514");
        vo.setWhatsapp_opt_in("1");
        vo.setConsent_source("App");

        return vo;
    }
}
