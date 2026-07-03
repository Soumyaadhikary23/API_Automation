package com.rebelfoods.eatsure.pojo.testdata.ordering;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderHistoryTestDataWrapper {

    @JsonProperty("testData")
    private List<OrderHistoryTestData> testData;
    
}
