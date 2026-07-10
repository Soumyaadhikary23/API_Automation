package com.rebelfoods.eatsure.dataproviders;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.storefront.GetV3LoyaltyTestWrapper;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.IOException;

@Slf4j
public class GetV3LoyaltyDataProvider {

    private static GetV3LoyaltyTestWrapper.GetV3LoyaltyTestDataWrapper loadV3loyaltyTestData() {
        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/"
                + environment + "/V3LoyaltyTestData.json";

        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), GetV3LoyaltyTestWrapper.GetV3LoyaltyTestDataWrapper.class);
        } catch (IOException e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    @DataProvider(name = "mustHaveV3loyaltyData")
    public static Object[][] getMustHaveData() {
        return filterByTestType("mustHave");
    }

    @DataProvider(name = "goodToHaveV3loyaltyData")
    public static Object[][] getGoodToHaveData() {
        return filterByTestType("goodToHave");
    }

    @DataProvider(name = "negativeV3loyaltyData")
    public static Object[][] getNegativeData() {
        return filterByTestType("negative");
    }

    private static Object[][] filterByTestType(String testType) {
        GetV3LoyaltyTestWrapper.GetV3LoyaltyTestDataWrapper wrapper = loadV3loyaltyTestData();
        return wrapper.getTestData().stream()
                .filter(data -> testType.equals(data.getTestType()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }


}
