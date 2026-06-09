package com.rebelfoods.eatsure.tests.storefront;

import com.rebelfoods.eatsure.pojo.testdata.customer.GetCustomerAllDetails;
import lombok.extern.slf4j.Slf4j;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import org.testng.annotations.Test;
import io.restassured.response.Response;

import com.rebelfoods.eatsure.api.storeFront.GetCustomerAllDetailsApi;
import com.rebelfoods.eatsure.dataproviders.GetCustomerAllDetailsDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.cart.GetCancellationPolicyTestData;



@Slf4j
public class GetCustomerAllDetailsTests {

    @Feature("StoreFront - Get Customer All Details - API tests[/v3/customer/get_customer_all_details.json]")
    @Test(groups = { "RegressionTest", "storefrontRegression", "getCustomerAllDetailsRegression" }, 
    dataProvider = "mustHaveGetCustomerAllDetailsData", dataProviderClass = GetCustomerAllDetailsDataProvider.class)
    @Severity(SeverityLevel.CRITICAL)
    public void testGetCustomerAllDetails(GetCustomerAllDetails testData) {
       log.info("=== Must-Have: {} ===", testData.getTestName()); 

       Response response = GetCustomerAllDetailsApi.getCustomerAllDetails(
               testData.getAppVersion(),
               testData.getDeviceId(),
               testData.getClientOs());

       log.info("GetCustomerAllDetails status code: {}", response.getStatusCode());
    }

}
