package com.rebelfoods.eatsure.tests.storefront.mami;


import com.rebelfoods.eatsure.api.mami.GetMasterConfigAPI;
import com.rebelfoods.eatsure.asserts.mami.VerifyMasterConfigResponse;
import com.rebelfoods.eatsure.dataproviders.MasterConfigDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.mami.GetMasterConfigTestData;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

@Feature("StoreFront - Get MaterConfig - API tests[v3/mami/get_master_config.json]")
@Severity(SeverityLevel.CRITICAL)
@Test(groups = {"RegressionTest", "cartRegression"})
@Slf4j
public class GetMasterConfigTests {
    @Test(groups = {"RegressionTest", "storefrontRegression", "getMasterConfigRegression"},
            dataProvider = "mustHaveGetMasterConfigData",
            dataProviderClass = MasterConfigDataProvider.class)

    public void mustHaveGetMasterConfigData(GetMasterConfigTestData testData) {
        log.info("=== Must-Have: {} ===", testData.getTestName());
        Response respons=GetMasterConfigAPI.getMasterConfigs(
                testData.getClientOs(),
                testData.getStoreId(),
                testData.getAnakin());

        VerifyMasterConfigResponse.assertThat(respons)
                .statusCodeIs(testData.getExpectedStatusCode())
                .responseTimeIsLessThan(500)
                .validateSchema()
                .validateStatus();
        log.info("GetCustomerAllDetails status code: {}", respons.getStatusCode());


    }


}
