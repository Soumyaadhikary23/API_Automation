package com.rebelfoods.eatsure.pojo.testdata.cart;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetCancellationPolicyTestDataWrapper {

    @JsonProperty("testData")
    private List<GetCancellationPolicyTestData> testData;
    
}
