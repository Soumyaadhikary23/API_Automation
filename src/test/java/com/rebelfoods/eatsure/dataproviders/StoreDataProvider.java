package com.rebelfoods.eatsure.dataproviders;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.storefront.GetStoreTestDataWrapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class StoreDataProvider {

    private static GetStoreTestDataWrapper loadTestData() {
        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/"
                + environment + "/getStoreTestData.json";

        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), GetStoreTestDataWrapper.class);
        } catch (IOException e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    @DataProvider(name = "validStoreDataAllPlatforms")
    public static Object[][] getValidStoreDataForAllPlatforms() {
        GetStoreTestDataWrapper wrapper = loadTestData();
        return wrapper.getTestData().stream()
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }

    @DataProvider(name = "bhandupStoreData")
    public static Object[][] getBhandupStoreData() {
        GetStoreTestDataWrapper wrapper = loadTestData();
        return wrapper.getTestData().stream()
                .filter(data -> "PST039055509".equals(data.getExpectedStoreCode()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }

}
