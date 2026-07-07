package com.rebelfoods.eatsure.pojo.testdata.customer;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetCustomerAllDetails {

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

    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode2;

}



