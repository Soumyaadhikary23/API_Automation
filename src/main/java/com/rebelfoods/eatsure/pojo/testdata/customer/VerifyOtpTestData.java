package com.rebelfoods.eatsure.pojo.testdata.customer;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class VerifyOtpTestData {

    @JsonProperty("testName")
    private String testName;

    @JsonProperty("testType")
    private String testType;

    @JsonProperty("appVersion")
    private String appVersion;

    @JsonProperty("deviceId")
    private String deviceId;

    @JsonProperty("clientOs")
    private String clientOs;

    @JsonProperty("clientSource")
    private String clientSource;

    @JsonProperty("phoneNumber")
    private String phoneNumber;

    @JsonProperty("otp")
    private String otp;

    @JsonProperty("dialingCode")
    private String dialingCode;

    @JsonProperty("whatsappOptIn")
    private Integer whatsappOptIn;

    @JsonProperty("brandId")
    private Integer brandId;

    @JsonProperty("clientSourceBody")
    private Integer clientSourceBody;

    @JsonProperty("consentSource")
    private String consentSource;

    @JsonProperty("sendPlotlineEvents")
    private String sendPlotlineEvents;

    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode;

    @JsonProperty("expectedMessage")
    private String expectedMessage;

    @JsonProperty("expectedStatusCodeValue")
    private Integer expectedStatusCodeValue;

    @JsonProperty("expectedOtpVerifiedMessage")
    private String expectedOtpVerifiedMessage;

    @JsonProperty("expectedPhoneNumber")
    private String expectedPhoneNumber;

    @JsonProperty("expectedCustomerName")
    private String expectedCustomerName;

    @JsonProperty("expectedCustomerStatus")
    private String expectedCustomerStatus;

    @JsonProperty("expectedErrorCode")
    private Integer expectedErrorCode;

    @JsonProperty("expectedErrorMessage")
    private String expectedErrorMessage;

    @JsonProperty("validateResponseBody")
    private Boolean validateResponseBody;

    @JsonProperty("generateOtpFirst")
    private Boolean generateOtpFirst;

    @JsonProperty("expectedBusinessErrorCode")
    private Integer expectedBusinessErrorCode;

    @JsonProperty("expectedData")
    private String expectedData;
    
    @JsonProperty("expectedStatus")
    private String expectedStatus;
}

