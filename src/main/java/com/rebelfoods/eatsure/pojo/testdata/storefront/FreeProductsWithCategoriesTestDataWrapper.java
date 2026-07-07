package com.rebelfoods.eatsure.pojo.testdata.storefront;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class FreeProductsWithCategoriesTestDataWrapper {

    @JsonProperty("testData")
    private List<FreeProductsWithCategoriesTestData> testData;
    
}
