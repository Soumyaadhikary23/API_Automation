package com.rebelfoods.eatsure.utils;

//enum is special class in java which has collection of constant or method
public enum ApiEndpoint {

    GenerateOTPAPI("/v3/customer/generate_otp.json"),
    GetOTP("/v1/customer/get_otp_by_phone_number.json"),
    VerifyOTPAPI("v3/customer/verify_otp.json"),
    GetAllAddressesAPI("/v3/customer/get_all_addresses.json"),
    GetCustomerAllDetails("/v3/customer/get/all/details.json");


    private String resource;

    ApiEndpoint(String resource) {
        this.resource = resource;
    }

    public String getResource() {
        return resource;
    }

}
