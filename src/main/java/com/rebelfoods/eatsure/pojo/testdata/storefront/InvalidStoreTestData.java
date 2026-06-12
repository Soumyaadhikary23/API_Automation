package com.rebelfoods.eatsure.pojo.testdata.storefront;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class InvalidStoreTestData {
    
    @JsonProperty("testName")
    private String testName;
    
    @JsonProperty("latitude")
    private String latitude;
    
    @JsonProperty("longitude")
    private String longitude;
}
