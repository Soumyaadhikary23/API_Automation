package com.rebelfoods.eatsure.utils;

import java.io.IOException;

import com.rebelfoods.eatsure.pojo.GenerateOTP;
import com.rebelfoods.eatsure.pojo.VerifyOTP;

public class TestDataBuild extends Utils {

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
        vo.setDevice_id(Utils.getGlobalValue("deviceid"));
        vo.setOtp(otp);
        vo.setBrand_id("134");
        vo.setClient_source("13");
        vo.setDialing_code("91");
        vo.setPhone_number(Utils.getGlobalValue("mobile_number"));
        vo.setWhatsapp_opt_in("1");
        vo.setConsent_source("App");

        return vo;
    }

}
