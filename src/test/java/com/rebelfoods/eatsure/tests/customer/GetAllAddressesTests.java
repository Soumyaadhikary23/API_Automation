package com.rebelfoods.eatsure.tests.customer;

import com.rebelfoods.eatsure.api.cart.GetCancellationPolicyAPI;
import com.rebelfoods.eatsure.asserts.cart.VerifyCancellationPolicyResponse;
import com.rebelfoods.eatsure.dataproviders.GetCancellationPolicyDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.cart.GetCancellationPolicyTestData;
import com.rebelfoods.eatsure.tests.BaseTest;

import io.qameta.allure.Feature;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

import org.testng.annotations.Test;

public class GetAllAddressesTests {

@Feature("Get All Addresses - API tests[/v1/store/get_all_addresses.json]")
@Slf4j
@Test(groups = {"RegressionTest", "customerRegression"})
public class GetAllAddressesTests extends BaseTest {

     @Test(description = "Verify Get All Addresses API returns success response with correct data across platforms", dataProvider = "mustHaveGetAllAddressesData", dataProviderClass = GetAllAddressesDataProvider.class, groups = {"getAllAddressesTests"})  

     public void testGetAllAddressesWithCompleteValidationsAcrossPlatforms(GetAllAddressesTestData testData) {

          Response response = GetAllAddressesAPI.get(testData.getBrandId(), testData.getClientOs(), testData.getDeviceId(), testData.getAppVersion());

          VerifyGetAllAddressesResponse.assertThat(response)
          .statusCodeIs(200)
          .responseTimeIsLessThan(5000L)
          .matchesSchema("schemas/get-all-addresses-schema.json")
          .assertAll();

          log.info("All validations completed successfully for {} platform", testData.getClientOs());  
     }       
}
