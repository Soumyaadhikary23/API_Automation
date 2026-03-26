package com.rebelfoods.eatsure.builders.customer;

import com.rebelfoods.eatsure.pojo.request.customer.GenerateOtpRequest;
import com.rebelfoods.eatsure.pojo.testdata.customer.GenerateOtpTestData;

public final class GenerateOtpRequestBuilder {

    private GenerateOtpRequestBuilder() {
    }

    public static GenerateOtpRequest buildRequest(GenerateOtpTestData testData) {
        GenerateOtpRequest request = new GenerateOtpRequest();
        request.setPhoneNumber(testData.getPhoneNumber());
        request.setCountryCode(testData.getCountryCode());
        request.setDialingCode(testData.getDialingCode());
        request.setIsNewCustomer(testData.getIsNewCustomer());
        request.setCommunicationChannel(testData.getCommunicationChannel());
        return request;
    }
}
