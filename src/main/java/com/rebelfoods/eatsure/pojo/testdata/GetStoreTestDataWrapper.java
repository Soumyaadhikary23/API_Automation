package com.rebelfoods.eatsure.pojo.testdata;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.rebelfoods.eatsure.pojo.testdata.storefront.StoreTestData;

import lombok.Data;

@Data
public class GetStoreTestDataWrapper {
    
    @JsonProperty("testData")
    private List<StoreTestData> testData;
}
