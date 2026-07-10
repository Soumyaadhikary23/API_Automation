package com.rebelfoods.eatsure.dataproviders;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.mami.GetMasterConfigTestWrapper;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.IOException;


@Slf4j
public class GetMasterConfigDataProvider {

    private static GetMasterConfigTestWrapper.GetMasterConfigTestDataWrapper loadMasterConfigTestdata() {
        String environment = ConfigFactory.getConfig().environment();
        String filePath=System.getProperty("user.dir") + "/src/test/resources/test-data/" + environment
                + "/getMasterConfig.json";

        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File((filePath)),
                    GetMasterConfigTestWrapper.GetMasterConfigTestDataWrapper.class);
        } catch (IOException e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }

    }
    @DataProvider(name = "mustHaveGetMasterConfigData")
    public static Object[][] getMustHaveData() {
        return filterByTestType("mustHave");
    }

    @DataProvider(name = "goodToHaveGetMasterConfigData")
    public static Object[][] getGoodToHaveData() {
        return filterByTestType("goodToHave");
    }

    @DataProvider(name = "negativeGetMasterConfigData")
    public static Object[][] getNegativeData() {
        return filterByTestType("negative");
    }

    @DataProvider(name = "schemaGetMasterConfigData")
    public static Object[][] getSchemaData() {
        return filterByTestType("schema");
    }

    private static Object[][] filterByTestType(String testType) {
        GetMasterConfigTestWrapper.GetMasterConfigTestDataWrapper wrapper = loadMasterConfigTestdata();
        return wrapper.getTestData().stream()
                .filter(data -> testType.equals(data.getTestType()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }
}
