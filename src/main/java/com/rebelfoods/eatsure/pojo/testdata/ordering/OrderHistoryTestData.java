package com.rebelfoods.eatsure.pojo.testdata.ordering;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderHistoryTestData {

    @JsonProperty("testName")
    private String testName;

    @JsonProperty("testType")
    private String testType;

    @JsonProperty("customerId")
    private String customerId;

    @JsonProperty("appVersion")
    private String appVersion;

    @JsonProperty("deviceId")
    private String deviceId;

    @JsonProperty("clientOs")
    private String clientOs;

    @JsonProperty("brandId")
    private String brandId;

    @JsonProperty("expectedStatusCode")
    private int expectedStatusCode;

    @JsonProperty("expectedMessage")
    private String expectedMessage;

    @JsonProperty("expectedErrorCode")
    private int expectedErrorCode;
    
}
