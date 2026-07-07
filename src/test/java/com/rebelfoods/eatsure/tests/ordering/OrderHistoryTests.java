package com.rebelfoods.eatsure.tests.ordering;

import io.qameta.allure.Feature;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.ordering.OrderHistoryAPI;
import com.rebelfoods.eatsure.asserts.ordering.VerifyOrderHistoryResponse;
import com.rebelfoods.eatsure.dataproviders.OrderHistoryDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.ordering.OrderHistoryTestData;

@Feature("Order History - API tests[/v4/order/history.json]")
@Slf4j
@Test(groups = {"RegressionTest", "orderingRegression"})
public class OrderHistoryTests {

    @Test(description = "Verify Order History API returns success response across platforms for customer having past orders", dataProvider = "mustHaveOrderHistoryData", dataProviderClass = OrderHistoryDataProvider.class, groups = {"orderHistoryTests"}) 

    public void testOrderHistoryForCustomerWithPastOrders(OrderHistoryTestData testData) {

        Response response = OrderHistoryAPI.get(testData.getCustomerId(), testData.getAppVersion(), testData.getDeviceId(), testData.getClientOs(), testData.getBrandId());

        VerifyOrderHistoryResponse.assertThat(response)
        .statusCodeIs(testData.getExpectedStatusCode())
        .responseTimeIsLessThan(5000L)
        .matchesSchema("schemas/order-history-schema.json")
        .assertAll();

        log.info("All validations completed successfully for {} platform", testData.getClientOs()); 
    }

    @Test(description = "Verify Order History API returns error response for missing client os in API params", dataProvider = "missingClientOsOrderHistoryData", dataProviderClass = OrderHistoryDataProvider.class, groups = {"orderHistoryTests"}) 

    public void testOrderHistoryWithMissingClientOs(OrderHistoryTestData testData) {

        Response response = OrderHistoryAPI.getWithoutClientOs(testData.getCustomerId(), testData.getAppVersion(), testData.getDeviceId(), testData.getClientOs(), testData.getBrandId());

        VerifyOrderHistoryResponse.assertThat(response)
        .statusCodeIs(testData.getExpectedStatusCode())
        .responseTimeIsLessThan(5000L)
        .validateMessage(testData.getExpectedMessage())
        .validateErrorCode(testData.getExpectedErrorCode())
        .assertAll();

        log.info("Negative testing completed"); 
    }
}
