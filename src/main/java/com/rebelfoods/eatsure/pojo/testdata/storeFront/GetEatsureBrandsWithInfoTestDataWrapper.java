package com.rebelfoods.eatsure.pojo.testdata.storefront;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetEatsureBrandsWithInfoTestDataWrapper {

    @JsonProperty("testData")
    private List<GetEatsureBrandsWithInfoTestData> testData;
    
}
