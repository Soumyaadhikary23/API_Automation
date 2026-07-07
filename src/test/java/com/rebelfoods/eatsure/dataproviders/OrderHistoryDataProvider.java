package com.rebelfoods.eatsure.dataproviders;

import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.ordering.OrderHistoryTestDataWrapper;
import com.rebelfoods.eatsure.pojo.testdata.storefront.GetEatsureBrandsWithInfoTestDataWrapper;
import com.fasterxml.jackson.databind.ObjectMapper; 

import lombok.extern.slf4j.Slf4j;
import java.io.File;

import org.testng.annotations.DataProvider;

@Slf4j
public class OrderHistoryDataProvider {

    private static OrderHistoryTestDataWrapper loadOrderHistoryTestData() {

        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/" + environment + "/orderHistoryTestData.json";

         System.out.println("File path: " + filePath);

         ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), OrderHistoryTestDataWrapper.class);
        } catch (Exception e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    @DataProvider(name = "mustHaveOrderHistoryData")
    public static Object[][] getMustHaveData() {
        return filterByTestType("mustHave");
    }

    @DataProvider(name = "missingClientOsOrderHistoryData")
    public static Object[][] getMissingClientOsData() {
        return filterByTestType("missingClientOs");
    }
    
    private static Object[][] filterByTestType(String testType) {
        OrderHistoryTestDataWrapper testData = loadOrderHistoryTestData();
        return testData.getTestData().stream()
                .filter(testDataItem -> testDataItem.getTestType().equals(testType))
                .map(testDataItem -> new Object[]{testDataItem})
                .toArray(Object[][]::new);
    }
}
