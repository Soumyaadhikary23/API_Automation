package com.rebelfoods.eatsure.builders.customer;

import com.rebelfoods.eatsure.pojo.request.customer.VerifyOtpRequest;
import com.rebelfoods.eatsure.pojo.testdata.customer.VerifyOtpTestData;

public final class VerifyOtpRequestBuilder {

    private VerifyOtpRequestBuilder() {
    }

    public static VerifyOtpRequest buildRequest(VerifyOtpTestData testData) {
        VerifyOtpRequest request = new VerifyOtpRequest();
        request.setDeviceId(testData.getDeviceId());
        request.setPhoneNumber(testData.getPhoneNumber());
        request.setOtp(testData.getOtp());
        request.setDialingCode(testData.getDialingCode());
        request.setWhatsappOptIn(testData.getWhatsappOptIn());
        request.setBrandId(testData.getBrandId());
        request.setClientSource(testData.getClientSourceBody());
        request.setConsentSource(testData.getConsentSource());
        request.setSendPlotlineEvents(testData.getSendPlotlineEvents());
        return request;
    }
}
