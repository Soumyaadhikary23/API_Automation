package com.rebelfoods.eatsure.dataproviders;

import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.storefront.FreeProductsWithCategoriesTestDataWrapper;

import lombok.extern.slf4j.Slf4j;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

import org.testng.annotations.DataProvider;

@Slf4j
public class FreeProductsWithCategoriesDataProvider {

    private static FreeProductsWithCategoriesTestDataWrapper loadFreeProductsWithCategoriesTestData() {

        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/" + environment + "/freeProductsWithCategoriesTestData.json";

         System.out.println("File path: " + filePath);

         ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), FreeProductsWithCategoriesTestDataWrapper.class);
        } catch (Exception e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    @DataProvider(name = "mustHaveFreeProductsWithCategoriesData")
    public static Object[][] getMustHaveData() {
        return filterByTestType("mustHave");
    }

    @DataProvider(name = "missingStoreIdFreeProductsWithCategoriesData")
    public static Object[][] getMissingStoreIdData() {
        return filterByTestType("missingStoreId");
    }

    @DataProvider(name = "schemaValidationFreeProductsWithCategoriesData")
    public static Object[][] getSchemaValidationData() {
        return filterByTestType("schemaValidation");
    }

     private static Object[][] filterByTestType(String testType) {
        FreeProductsWithCategoriesTestDataWrapper wrapper = loadFreeProductsWithCategoriesTestData();
        return wrapper.getTestData().stream()
                .filter(data -> testType.equals(data.getTestType()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }
}
