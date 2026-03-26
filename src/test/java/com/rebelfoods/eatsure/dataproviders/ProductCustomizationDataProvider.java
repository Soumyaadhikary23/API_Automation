package com.rebelfoods.eatsure.dataproviders;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.mami.ProductCustomizationTestDataWrapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ProductCustomizationDataProvider {

    private static ProductCustomizationTestDataWrapper loadProductCustomizationTestData() {
        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/"
                + environment + "/productCustomizationTestData.json";

        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), ProductCustomizationTestDataWrapper.class);
        } catch (IOException e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    @DataProvider(name = "mustHaveProductCustomizationData")
    public static Object[][] getMustHaveProductCustomizationData() {
        return filterByProductCustomizationTestType("mustHave");
    }

    @DataProvider(name = "goodToHaveProductCustomizationData")
    public static Object[][] getGoodToHaveProductCustomizationData() {
        return filterByProductCustomizationTestType("goodToHave");
    }

    @DataProvider(name = "negativeProductCustomizationData")
    public static Object[][] getNegativeProductCustomizationData() {
        return filterByProductCustomizationTestType("negative");
    }

    @DataProvider(name = "schemaProductCustomizationData")
    public static Object[][] getSchemaProductCustomizationData() {
        return filterByProductCustomizationTestType("schema");
    }

    private static Object[][] filterByProductCustomizationTestType(String testType) {
        ProductCustomizationTestDataWrapper wrapper = loadProductCustomizationTestData();
        return wrapper.getTestData().stream()
                .filter(data -> testType.equals(data.getTestType()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }

}
