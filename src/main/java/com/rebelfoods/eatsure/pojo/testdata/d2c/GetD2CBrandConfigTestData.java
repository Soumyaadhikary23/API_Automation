package com.rebelfoods.eatsure.pojo.testdata.d2c;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetD2CBrandConfigTestData {

    @JsonProperty("testName")
    private String testName;
    
    @JsonProperty("testType")
    private String testType;

    @JsonProperty("name")
    private String name;
    
    @JsonProperty("appVersion")
    private String appVersion;
    
    @JsonProperty("deviceId")
    private String deviceId;
    
    @JsonProperty("clientOs")
    private String clientOs;
    
    @JsonProperty("expectedStatusCode")
    private int expectedStatusCode;
    
    @JsonProperty("expectedMessage")
    private String expectedMessage;
    
}
