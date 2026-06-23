package com.rebelfoods.eatsure.dataproviders;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.testdata.customer.GenerateOtpTestDataWrapper;
import com.rebelfoods.eatsure.pojo.testdata.customer.VerifyOtpTestDataWrapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CustomerDataProvider {

    // ── Generate OTP ──

    private static GenerateOtpTestDataWrapper loadGenerateOtpTestData() {
        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/"
                + environment + "/generateOtpTestData.json";

        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), GenerateOtpTestDataWrapper.class);
        } catch (IOException e) {
            log.error("Failed to load test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    @DataProvider(name = "mustHaveGenerateOtpData")
    public static Object[][] getMustHaveData() {
        return filterByTestType("mustHave");
    }

    @DataProvider(name = "goodToHaveGenerateOtpData")
    public static Object[][] getGoodToHaveData() {
        return filterByTestType("goodToHave");
    }

    @DataProvider(name = "negativeGenerateOtpData")
    public static Object[][] getNegativeData() {
        return filterByTestType("negative");
    }

    private static Object[][] filterByTestType(String testType) {
        GenerateOtpTestDataWrapper wrapper = loadGenerateOtpTestData();
        return wrapper.getTestData().stream()
                .filter(data -> testType.equals(data.getTestType()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }

    // ── Verify OTP ──

    private static VerifyOtpTestDataWrapper loadVerifyOtpTestData() {
        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/"
                + environment + "/verifyOtpTestData.json";

        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), VerifyOtpTestDataWrapper.class);
        } catch (IOException e) {
            log.error("Failed to load verify OTP test data from: {}", filePath, e);
            throw new RuntimeException("Failed to load verify OTP test data", e);
        }
    }

    @DataProvider(name = "mustHaveVerifyOtpData")
    public static Object[][] getMustHaveVerifyOtpData() {
        return filterVerifyOtpByTestType("mustHave");
    }

    @DataProvider(name = "invalidOtpVerifyOtpData")
    public static Object[][] getInvalidOtpVerifyOtpData() {
        return filterVerifyOtpByTestType("invalidOtp");
    }

    @DataProvider(name = "blankPhoneNumberVerifyOtpData")
    public static Object[][] getBlankPhoneNumberVerifyOtpData() {
        return filterVerifyOtpByTestType("blankPhoneNumber");
    }

    @DataProvider(name = "blankOtpVerifyOtpData")
    public static Object[][] getBlankOtpVerifyOtpData() {
        return filterVerifyOtpByTestType("blankOtp");
    }

    private static Object[][] filterVerifyOtpByTestType(String testType) {
        VerifyOtpTestDataWrapper wrapper = loadVerifyOtpTestData();
        return wrapper.getTestData().stream()
                .filter(data -> testType.equals(data.getTestType()))
                .map(data -> new Object[] { data })
                .toArray(Object[][]::new);
    }

}
