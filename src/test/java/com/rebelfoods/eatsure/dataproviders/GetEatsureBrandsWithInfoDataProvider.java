package com.rebelfoods.eatsure.dataproviders;

import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.storefront.GetEatsureBrandsWithInfoTestDataWrapper;
import com.fasterxml.jackson.databind.ObjectMapper; 

import lombok.extern.slf4j.Slf4j;
import java.io.File;

import org.testng.annotations.DataProvider;

@Slf4j
public class GetEatsureBrandsWithInfoDataProvider {

     private static GetEatsureBrandsWithInfoTestDataWrapper loadGetEatsureBrandsWithInfoTestData() {

        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/" + environment + "/getEatsureBrandsWithInfoTestData.json";

         System.out.println("File path: " + filePath);

         ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), GetEatsureBrandsWithInfoTestDataWrapper.class);
        } catch (Exception e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

     @DataProvider(name = "mustHaveGetEatsureBrandsWithInfoData")
    public static Object[][] getMustHaveData() {
        return filterByTestType("mustHave");
    }

    @DataProvider(name = "schemaGetEatsureBrandsWithInfoData")
    public static Object[][] getSchemaData() {
        return filterByTestType("schema");
    }

    private static Object[][] filterByTestType(String testType) {
        GetEatsureBrandsWithInfoTestDataWrapper wrapper = loadGetEatsureBrandsWithInfoTestData();
        return wrapper.getTestData().stream()
                .filter(data -> testType.equals(data.getTestType()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }
}
