package com.rebelfoods.eatsure.dataproviders;

import lombok.extern.slf4j.Slf4j;
import java.io.File;

import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.customer.GetAllAddressesTestDataWrapper;

@Slf4j
public class GetAllAddressesDataProvider {

     private static GetAllAddressesTestDataWrapper loadGetAllAddressesTestData() {

        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/" + environment + "/getAllAddressesTestData.json";

         System.out.println("File path: " + filePath);

         ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), GetAllAddressesTestDataWrapper.class);
        } catch (Exception e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    @DataProvider(name = "mustHaveGetAllAddressesData")
    public static Object[][] getMustHaveData() {
        return filterByTestType("mustHave");
    }

    @DataProvider(name = "missingClientOsGetAllAddressesData")
    public static Object[][] getMissingClientOsData() {
        return filterByTestType("missingClientOs");
    }

    private static Object[][] filterByTestType(String testType) {
        GetAllAddressesTestDataWrapper wrapper = loadGetAllAddressesTestData();
        return wrapper.getTestData().stream()
                .filter(data -> testType.equals(data.getTestType()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }
}
