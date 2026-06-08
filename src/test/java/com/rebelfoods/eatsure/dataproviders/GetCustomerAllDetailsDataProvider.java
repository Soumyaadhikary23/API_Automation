package com.rebelfoods.eatsure.dataproviders;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.customer.GetCustomerAllDetialsTestWrapper.GetCustomerAllDetialsTestDataWrapper;


import lombok.extern.slf4j.Slf4j;

@Slf4j
public class GetCustomerAllDetailsDataProvider {

    private static GetCustomerAllDetialsTestDataWrapper loadCustomerAllDetailsTestData() {
        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/" + environment
                + "/getCustomerAllDetails.json";

        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), 
            GetCustomerAllDetialsTestDataWrapper.class);
        } catch (IOException e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    @DataProvider(name = "mustHaveGetCustomerAllDetailsData")
    public static Object[][] getMustHaveData() {
        return filterByTestType("mustHave");
    }

    @DataProvider(name = "goodToHaveGetCustomerAllDetailsData")
    public static Object[][] getGoodToHaveData() {
        return filterByTestType("goodToHave");
    }

    @DataProvider(name = "negativeGetCustomerAllDetailsData")
    public static Object[][] getNegativeData() {
        return filterByTestType("negative");
    }

    @DataProvider(name = "schemaGetCustomerAllDetailsData")
    public static Object[][] getSchemaData() {
        return filterByTestType("schema");
    }

    private static Object[][] filterByTestType(String testType) {
        GetCustomerAllDetialsTestDataWrapper wrapper = loadCustomerAllDetailsTestData();
        return wrapper.getTestData().stream()
                .filter(data -> testType.equals(data.getTestType()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }
}
