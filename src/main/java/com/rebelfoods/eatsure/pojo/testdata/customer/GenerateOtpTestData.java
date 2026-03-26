package com.rebelfoods.eatsure.pojo.testdata.customer;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GenerateOtpTestData {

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

    @JsonProperty("phoneNumber")
    private String phoneNumber;

    @JsonProperty("countryCode")
    private String countryCode;

    @JsonProperty("dialingCode")
    private String dialingCode;

    @JsonProperty("isNewCustomer")
    private Boolean isNewCustomer;

    @JsonProperty("communicationChannel")
    private String communicationChannel;

    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode;

    @JsonProperty("expectedMessage")
    private String expectedMessage;

    @JsonProperty("expectedStatusCodeValue")
    private Integer expectedStatusCodeValue;

    @JsonProperty("expectedMobileNumber")
    private String expectedMobileNumber;

    @JsonProperty("expectedSmsLimit")
    private Integer expectedSmsLimit;

    @JsonProperty("expectedWhatsappLimit")
    private Integer expectedWhatsappLimit;

    @JsonProperty("expectedErrorCode")
    private Integer expectedErrorCode;

    @JsonProperty("expectedErrorMessage")
    private String expectedErrorMessage;

    @JsonProperty("validateResponseBody")
    private Boolean validateResponseBody;

    @JsonProperty("hasChannelLimits")
    private Boolean hasChannelLimits;
}
