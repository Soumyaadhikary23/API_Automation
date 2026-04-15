package com.rebelfoods.eatsure.dataproviders;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.cart.GetCancellationPolicyTestDataWrapper;

import lombok.extern.slf4j.Slf4j;

import java.io.File;

import org.testng.annotations.DataProvider;

@Slf4j
public class GetCancellationPolicyDataProvider {

    private static GetCancellationPolicyTestDataWrapper loadCancellationPolicyTestData() {

        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/" + environment + "/getCancellationPolicyTestData.json";

        System.out.println("File path: " + filePath);
        
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), GetCancellationPolicyTestDataWrapper.class);
        } catch (Exception e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    @DataProvider(name = "mustHaveCancellationPolicyData")
    public static Object[][] getMustHaveData() {
        return filterByTestType("mustHave");
    }

    @DataProvider(name = "negativeCancellationPolicyData")
    public static Object[][] getNegativeData() {
        return filterByTestType("negative");
    }

    @DataProvider(name = "authTokenCancellationPolicyData")
    public static Object[][] getAuthTokenData() {
        return filterByTestType("authToken");
    }

    private static Object[][] filterByTestType(String testType) {
        GetCancellationPolicyTestDataWrapper wrapper = loadCancellationPolicyTestData();
        return wrapper.getTestData().stream()
                .filter(data -> testType.equals(data.getTestType()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }
}
