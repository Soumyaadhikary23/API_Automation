package com.rebelfoods.eatsure.dataproviders;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.constants.FrameworkConstants.CLIENT_OS;
import com.rebelfoods.eatsure.pojo.testdata.GetStoreTestDataWrapper;
import com.rebelfoods.eatsure.pojo.testdata.storeFront.StoreTestData;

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
        List<Object[]> testDataList = new ArrayList<>();
        
        for (StoreTestData data : wrapper.getTestData()) {
            for (CLIENT_OS clientOS : CLIENT_OS.values()) {
                testDataList.add(new Object[]{clientOS, data});
            }
        }
        
        return testDataList.toArray(new Object[0][]);
    }

    @DataProvider(name = "validStoreDataAndroid")
    public static Object[][] getValidStoreDataForAndroid() {
        GetStoreTestDataWrapper wrapper = loadTestData();
        List<Object[]> testDataList = new ArrayList<>();
        
        for (StoreTestData data : wrapper.getTestData()) {
            testDataList.add(new Object[]{CLIENT_OS.eatsure_android, data});
        }
        
        return testDataList.toArray(new Object[0][]);
    }

    @DataProvider(name = "validStoreDataIOS")
    public static Object[][] getValidStoreDataForIOS() {
        GetStoreTestDataWrapper wrapper = loadTestData();
        List<Object[]> testDataList = new ArrayList<>();
        
        for (StoreTestData data : wrapper.getTestData()) {
            testDataList.add(new Object[]{CLIENT_OS.eatsure_ios, data});
        }
        
        return testDataList.toArray(new Object[0][]);
    }

    @DataProvider(name = "validStoreDataWeb")
    public static Object[][] getValidStoreDataForWeb() {
        GetStoreTestDataWrapper wrapper = loadTestData();
        List<Object[]> testDataList = new ArrayList<>();
        
        for (StoreTestData data : wrapper.getTestData()) {
            testDataList.add(new Object[]{CLIENT_OS.eatsure_web, data});
        }
        
        return testDataList.toArray(new Object[0][]);
    }
}
