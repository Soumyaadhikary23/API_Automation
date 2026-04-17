package com.rebelfoods.eatsure.dataproviders;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.ordering.ClearCartTestDataWrapper;

import lombok.extern.slf4j.Slf4j;
import java.io.File;

import org.testng.annotations.DataProvider;

@Slf4j
public class ClearCartDataProvider {

    private static ClearCartTestDataWrapper loadClearCartTestData() {

        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/" + environment + "/clearCartTestData.json";

         System.out.println("File path: " + filePath);

         ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), ClearCartTestDataWrapper.class);
        } catch (Exception e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    @DataProvider(name = "mustHaveClearCartData")
    public static Object[][] getMustHaveData() {
        return filterByTestType("mustHave");
    }

    @DataProvider(name = "negativeClearCartData")
    public static Object[][] getNegativeData() {
        return filterByTestType("negative");
    }

    @DataProvider(name = "authTokenClearCartData")
    public static Object[][] getAuthTokenData() {
        return filterByTestType("authToken");
    }

    private static Object[][] filterByTestType(String testType) {
        ClearCartTestDataWrapper wrapper = loadClearCartTestData();
        return wrapper.getTestData().stream()
                .filter(data -> testType.equals(data.getTestType()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }

}
