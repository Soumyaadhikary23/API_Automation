package com.rebelfoods.eatsure.tests.storefront.mami;


import com.rebelfoods.eatsure.api.mami.GetMasterConfigAPI;
import com.rebelfoods.eatsure.asserts.mami.VerifyGetMasterConfigResponse;
import com.rebelfoods.eatsure.dataproviders.GetMasterConfigDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.mami.GetMasterConfigTestData;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

@Feature("StoreFront - Get Master Config - API tests[v3/mami/get_master_config.json]")
@Severity(SeverityLevel.CRITICAL)
@Test(groups = {"RegressionTest", "cartRegression"})
@Slf4j
public class GetMasterConfigTests {
    @Test(groups = {"RegressionTest", "storefrontRegression", "getMasterConfigRegression"},
            dataProvider = "mustHaveGetMasterConfigData",
            dataProviderClass = GetMasterConfigDataProvider.class)

    public void mustHaveGetMasterConfigData(GetMasterConfigTestData testData) {
        log.info("=== Must-Have: {} ===", testData.getTestName());
        Response respons=GetMasterConfigAPI.get(
                testData.getClientOs(),
                testData.getStoreId(),
                testData.getAnakin());

        VerifyGetMasterConfigResponse.assertThat(respons)
                .statusCodeIs(testData.getExpectedStatusCode())
                .responseTimeIsLessThan(500)
                .matchesSchema("schemas/get-master-config-schema.json")
                .validateStatus()
        ;
        log.info("GetCustomerAllDetails status code: {}", respons.getStatusCode());


    }

    @Test(groups = {"Negative"})
    public void verifyMasterConfigBlankStoreId() throws  Exception {
        Response respons=GetMasterConfigAPI.get(
                "eatsure_android",
                "",
                "eab8102088f011e894012940773d1c99");
                VerifyGetMasterConfigResponse.assertThat(respons)
                        .statusCodeIs(400)
                        .validateErrorMessage("Please send valid store_id and/or client_os");

    }

   

    @Test(groups = {"Negative"})
    public void verifyMasterConfigBlankClientOs() throws  Exception {
        Response respons=GetMasterConfigAPI.getMasterConfigDifferentData(
                "",
                "134",
                "eab8102088f011e894012940773d1c99");
                VerifyGetMasterConfigResponse.assertThat(respons)
                        .statusCodeIs(400)
                        .validateErrorMessage("Please send valid store_id and/or client_os");

    }



    @Test(groups = {"Negative"})
    public void verifyMasterConfigBlankAnakin() throws  Exception {
        Response respons=GetMasterConfigAPI.getMasterConfigDifferentData(
                "eatsure_android",
                "134",
                "");
                VerifyGetMasterConfigResponse.assertThat(respons)
                        .statusCodeIs(401)
                        .validateErrorMessage("Invalid/Missing token");

    }

    @Test(groups = {"Negative"})
    public void verifyMasterConfigWrongAnakin() throws  Exception {
        Response respons=GetMasterConfigAPI.getMasterConfigDifferentData(
                "eatsure_android",
                "134",
                "invalid_token");
                VerifyGetMasterConfigResponse.assertThat(respons)
                        .statusCodeIs(401)
                        .validateErrorMessage("Invalid/Missing token");

    }

    @Test(groups = {"Negative"})
    public void verifyMasterConfigMissingClientOs() throws  Exception {
        Response respons=GetMasterConfigAPI.getMasterConfigWithMissingParam(
                "eatsure_android",
                "134",
                "eab8102088f011e894012940773d1c99",
                "client_os");
                VerifyGetMasterConfigResponse.assertThat(respons)
                        .statusCodeIs(400)
                        .validateErrorMessage("Please send valid store_id and/or client_os");

    }

    @Test(groups = {"Negative"})
    public void verifyMasterConfigMissingStoreId() throws  Exception {
        Response respons=GetMasterConfigAPI.getMasterConfigWithMissingParam(
                "eatsure_android",
                "134",
                "eab8102088f011e894012940773d1c99",
                "store_id");
                VerifyGetMasterConfigResponse.assertThat(respons)
                        .statusCodeIs(400)
                        .validateErrorMessage("Please send valid store_id and/or client_os");

    }

    @Test(groups = {"Negative"})
    public void verifyMasterConfigMissingAnakin() throws  Exception {
        Response respons=GetMasterConfigAPI.getMasterConfigWithMissingParam(
                "eatsure_android",
                "134",
                "eab8102088f011e894012940773d1c99",
                "anakin");
                VerifyGetMasterConfigResponse.assertThat(respons)
                        .statusCodeIs(401)
                        .validateErrorMessage("Invalid/Missing token");

    }




}
