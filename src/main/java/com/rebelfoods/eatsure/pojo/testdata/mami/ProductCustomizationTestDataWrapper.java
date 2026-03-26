package com.rebelfoods.eatsure.pojo.testdata.mami;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductCustomizationTestDataWrapper {

    @JsonProperty("testData")
    private List<ProductCustomizationTestData> testData;
}
