package com.rebelfoods.eatsure.dataproviders;

import lombok.extern.slf4j.Slf4j;
import java.io.File;

import org.testng.annotations.DataProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.d2c.GetD2CBrandConfigTestDataWrapper;

@Slf4j
public class GetD2CBrandConfigDataProvider {

     private static GetD2CBrandConfigTestDataWrapper loadGetD2CBrandConfigTestData() {

        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/" + environment + "/getD2CBrandConfigTestData.json";

         System.out.println("File path: " + filePath);

         ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), GetD2CBrandConfigTestDataWrapper.class);
        } catch (Exception e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    @DataProvider(name = "mustHaveGetD2CBrandConfigData")
    public static Object[][] getMustHaveData() {
        return filterByTestType("mustHave");
    }

    @DataProvider(name = "missingNameGetD2CBrandConfigData")
    public static Object[][] getMissingNameData() {
        return filterByTestType("missingName");
    }

    @DataProvider(name = "missingClientOsGetD2CBrandConfigData")
    public static Object[][] getMissingClientOsData() {
        return filterByTestType("missingClientOs");
    }

    @DataProvider(name = "schemaValidationGetD2CBrandConfigData")
    public static Object[][] getSchemaValidationData() {
        return filterByTestType("schemaValidation");
    }
    
     private static Object[][] filterByTestType(String testType) {
        GetD2CBrandConfigTestDataWrapper wrapper = loadGetD2CBrandConfigTestData();
        return wrapper.getTestData().stream()
                .filter(data -> testType.equals(data.getTestType()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }
}
