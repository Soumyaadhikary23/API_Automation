package com.rebelfoods.eatsure.dataproviders;

import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.mami.StorefrontTestDataWrapper;

import org.testng.annotations.DataProvider;
import java.io.File;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class StorefrontDataProvider {

    private static StorefrontTestDataWrapper loadStorefrontTestData() {

        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/" + environment + "/storefrontTestData.json";

         System.out.println("File path: " + filePath);

         ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), StorefrontTestDataWrapper.class);
        } catch (Exception e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    @DataProvider(name = "mustHaveStorefrontData")
    public static Object[][] getMustHaveData() {
        return filterByTestType("mustHave");
    }

    @DataProvider(name = "missingStoreIdStorefrontData")
    public static Object[][] getMissingStoreIdData() {
        return filterByTestType("missingStoreId");
    }

    @DataProvider(name = "missingBrandIdStorefrontData")
    public static Object[][] getMissingBrandIdData() {
        return filterByTestType("missingBrandId");
    }

    @DataProvider(name = "missingClientOsStorefrontData")
    public static Object[][] getMissingClientOsData() {
        return filterByTestType("missingClientOs");
    }

    @DataProvider(name = "invalidStoreIdStorefrontData")
    public static Object[][] getInvalidStoreIdData() {
        return filterByTestType("invalidStoreId");
    }

    private static Object[][] filterByTestType(String testType) {
        StorefrontTestDataWrapper testData = loadStorefrontTestData();
        return testData.getTestData().stream()
                .filter(testDataItem -> testDataItem.getTestType().equals(testType))
                .map(testDataItem -> new Object[]{testDataItem})
                .toArray(Object[][]::new);
    }
}
