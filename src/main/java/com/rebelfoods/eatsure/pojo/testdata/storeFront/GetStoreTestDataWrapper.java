package com.rebelfoods.eatsure.pojo.testdata.storeFront;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class GetStoreTestDataWrapper {
    
    @JsonProperty("testData")
    private List<StoreTestData> testData;
}
