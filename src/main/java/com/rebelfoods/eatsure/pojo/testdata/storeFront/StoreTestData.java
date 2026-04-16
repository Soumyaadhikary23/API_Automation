package com.rebelfoods.eatsure.pojo.testdata.storeFront;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class StoreTestData {
    
    @JsonProperty("testName")
    private String testName;
    
    @JsonProperty("latitude")
    private String latitude;
    
    @JsonProperty("longitude")
    private String longitude;
    
    @JsonProperty("expectedStoreId")
    private Integer expectedStoreId;
    
    @JsonProperty("expectedStoreName")
    private String expectedStoreName;
    
    @JsonProperty("expectedStoreCode")
    private String expectedStoreCode;
    
    @JsonProperty("expectedCityName")
    private String expectedCityName;
    
    @JsonProperty("expectedCityId")
    private Integer expectedCityId;
    
    @JsonProperty("expectedLatitude")
    private Double expectedLatitude;
    
    @JsonProperty("expectedLongitude")
    private Double expectedLongitude;
    
    @JsonProperty("expectedLandmark")
    private String expectedLandmark;
    
    @JsonProperty("expectedStoreType")
    private String expectedStoreType;
    
    @JsonProperty("expectedIsRebelPlus")
    private Integer expectedIsRebelPlus;
    
    @JsonProperty("expectedStoreStatus")
    private String expectedStoreStatus;
    
    @JsonProperty("clientOs")
    private String clientOs;
    
    @JsonProperty("deviceId")
    private String deviceId;
}
