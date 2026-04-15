package com.rebelfoods.eatsure.pojo.testdata.cart;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetCancellationPolicyTestData {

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

    @JsonProperty("countryCode")
    private String countryCode;

    @JsonProperty("storeId")
    private String storeId;

    @JsonProperty("customerId")
    private String customerId;

    @JsonProperty("storeCode")
    private String storeCode;

    @JsonProperty("darthvader")
    private String darthvader;

    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode;

    @JsonProperty("expectedCode")
    private Integer expectedCode;

    @JsonProperty("expectedMessage")
    private String expectedMessage;

    @JsonProperty("expectedStatus")
    private String expectedStatus;

    @JsonProperty("expectedErrorCode")
    @JsonAlias("expectedError_Code")
    private Integer expectedErrorCode;

    @JsonProperty("expectedIsActive")
    private Integer expectedIsActive;

    @JsonProperty("expectedHeading")
    private String expectedHeading;

    @JsonProperty("expectedSubHeading")
    private String expectedSubHeading;

    @JsonProperty("expectedFooterText")
    private String expectedFooterText;

    @JsonProperty("expectedLinkUrl")
    private String expectedLinkUrl;

}
