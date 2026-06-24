package com.rebelfoods.eatsure.pojo.testdata.storefront;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetEatsureBrandsWithInfoTestData {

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

    @JsonProperty("storeId")
    private String storeId;

    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode;

    @JsonProperty("expectedCode")
    private Integer expectedCode;

    @JsonProperty("expectedMessage")
    private String expectedMessage;
    
    @JsonProperty("expectedErrorCode")
    private Integer expectedErrorCode;
    
}
