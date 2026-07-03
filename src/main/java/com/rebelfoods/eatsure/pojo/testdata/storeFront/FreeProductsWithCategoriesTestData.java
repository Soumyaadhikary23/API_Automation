package com.rebelfoods.eatsure.pojo.testdata.storefront;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class FreeProductsWithCategoriesTestData {

    @JsonProperty("testName")
    private String testName;

    @JsonProperty("testType")
    private String testType;

    @JsonProperty("brandId")
    private String brandId;

    @JsonProperty("deviceId")
    private String deviceId;

    @JsonProperty("totalAmount")
    private Integer totalAmount;

    @JsonProperty("appVersion")
    private String appVersion;

    @JsonProperty("storeId")
    private String storeId;

    @JsonProperty("clientOs")
    private String clientOs;

    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode;
    
    @JsonProperty("expectedStatus")
    private String expectedStatus;
    
    @JsonProperty("expectedMessage")
    private String expectedMessage;
    
    @JsonProperty("expectedErrorCode")
    private Integer expectedErrorCode;
}

