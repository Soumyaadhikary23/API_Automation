package com.rebelfoods.eatsure.pojo.testdata.customer;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetAllAddressesTestData {

    @JsonProperty("testName")
    private String testName;

    @JsonProperty("testType")
    private String testType;
    
    @JsonProperty("appVersion")
    private String appVersion;

    @JsonProperty("brandId")
    private String brandId;
    
    @JsonProperty("clientOs")
    private String clientOs;
    
    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode;
    
    @JsonProperty("expectedMessage")
    private String expectedMessage;
    
    @JsonProperty("expectedErrorCode")
    private Integer expectedErrorCode;
}
