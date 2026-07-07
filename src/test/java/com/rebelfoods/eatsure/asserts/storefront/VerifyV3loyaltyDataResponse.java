package com.rebelfoods.eatsure.asserts.storefront;

import com.rebelfoods.eatsure.asserts.VerifyResponse;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class VerifyV3loyaltyDataResponse extends VerifyResponse<VerifyV3loyaltyDataResponse> {
    public VerifyV3loyaltyDataResponse(Response response) {
            super(VerifyV3loyaltyDataResponse.class, response);
        }

        public static VerifyV3loyaltyDataResponse assertThat(Response response) {
            return new VerifyV3loyaltyDataResponse(response);
        }

        @Step("Validate response schema")
        public VerifyV3loyaltyDataResponse validateSchema() {

            response.then()
                    .assertThat()
                    .body(matchesJsonSchemaInClasspath("schemas/v3loyalty-schema.json"));

            return selfType;
        }

        @Step("Validate code is: {expectedCode}")
        public VerifyV3loyaltyDataResponse validateCode(Integer expectedCode) {
            Integer actualCode = response.jsonPath().getInt("code");
            softAssertions.assertThat(actualCode)
                    .describedAs("code")
                    .isEqualTo(expectedCode);
            return selfType;
        }

        @Step("Validate error message")
        public VerifyV3loyaltyDataResponse validateErrorMessage(String expectedMessage) {

            String actualMessage = response.jsonPath().getString("Message");
            if (actualMessage == null) {
                actualMessage = response.jsonPath().getString("message");
            }

            softAssertions.assertThat(actualMessage)
                    .describedAs("Error Message")
                    .isEqualTo(expectedMessage);

            return selfType;
        }

        @Step("Validate error_code is 0")
        public VerifyV3loyaltyDataResponse validateErrorCode() {
            Integer actualErrorCode = response.jsonPath().getInt("error_code");
            softAssertions.assertThat(actualErrorCode)
                    .describedAs("error_code should be 0")
                    .isEqualTo(0);
            return selfType;
        }

        @Step("Validate loyalty_card_data exists")
        public VerifyV3loyaltyDataResponse validateLoyaltyCardDataExists() {
            Object loyaltyCardData = response.jsonPath().get("data.loyalty_card_data");
            softAssertions.assertThat(loyaltyCardData)
                    .describedAs("loyalty_card_data should exist")
                    .isNotNull();
            return selfType;
        }

        @Step("Validate card_type")
        public VerifyV3loyaltyDataResponse validateCardType(String expectedCardType) {
            String actualCardType = response.jsonPath().getString("data.loyalty_card_data.card_type");
            softAssertions.assertThat(actualCardType)
                    .describedAs("card_type")
                    .isEqualTo(expectedCardType);
            return selfType;
        }

        @Step("Validate benefits array exists")
        public VerifyV3loyaltyDataResponse validateBenefitsExist() {
            Object benefits = response.jsonPath().get("data.loyalty_card_data.benefits");
            softAssertions.assertThat(benefits)
                    .describedAs("benefits array should exist")
                    .isNotNull();
            return selfType;
        }

        @Step("Validate loyalty plan id")
        public VerifyV3loyaltyDataResponse validateLoyaltyPlanId(Integer expectedPlanId) {
            Integer actualPlanId = response.jsonPath().getInt("data.loyalty_card_data.plan_data.loyalty_plan_id");
            softAssertions.assertThat(actualPlanId)
                    .describedAs("loyalty_plan_id")
                    .isEqualTo(expectedPlanId);
            return selfType;
        }

        @Step("Validate loyalty plan name")
        public VerifyV3loyaltyDataResponse validateLoyaltyPlanName(String expectedPlanName) {
            String actualPlanName = response.jsonPath().getString("data.loyalty_card_data.plan_data.plan_name");
            softAssertions.assertThat(actualPlanName)
                    .describedAs("plan_name")
                    .isEqualTo(expectedPlanName);
            return selfType;
        }

        @Step("Validate loyalty_savings_copies exists")
        public VerifyV3loyaltyDataResponse validateLoyaltySavingsCopiesExist() {
            Object savingsCopies = response.jsonPath().get("data.loyalty_savings_copies");
            softAssertions.assertThat(savingsCopies)
                    .describedAs("loyalty_savings_copies should exist")
                    .isNotNull();
            return selfType;
        }

        @Step("Validate customer_migration_data exists")
        public VerifyV3loyaltyDataResponse validateCustomerMigrationDataExists() {
            Object migrationData = response.jsonPath().get("data.customer_migration_data");
            softAssertions.assertThat(migrationData)
                    .describedAs("customer_migration_data should exist")
                    .isNotNull();
            return selfType;
        }

        @Step("Validate missing loyalty parameters error message")
        public VerifyV3loyaltyDataResponse validateMissingLoyaltyParamsError() {
            String actualMessage = response.jsonPath().getString("message");
            if (actualMessage == null) {
                actualMessage = response.jsonPath().getString("Message");
            }
            softAssertions.assertThat(actualMessage)
                    .describedAs("Error message should indicate missing loyalty parameters")
                    .contains("loyalty_profile and loyalty_card_data both params are missing");
            return selfType;
        }

        @Step("Validate missing mode parameter error message")
        public VerifyV3loyaltyDataResponse validateMissingModeParamError() {
            String actualMessage = response.jsonPath().getString("message");
            if (actualMessage == null) {
                actualMessage = response.jsonPath().getString("Message");
            }
            softAssertions.assertThat(actualMessage)
                    .describedAs("Error message should indicate missing mode parameter")
                    .contains("mode");
            return selfType;
        }

        @Step("Validate missing store_id parameter error message")
        public VerifyV3loyaltyDataResponse validateMissingStoreIdParamError() {
            String actualMessage = response.jsonPath().getString("message");
            if (actualMessage == null) {
                actualMessage = response.jsonPath().getString("Message");
            }
            softAssertions.assertThat(actualMessage)
                    .describedAs("Error message should indicate missing store_id parameter")
                    .contains("store_id");
            return selfType;
        }

        @Step("Validate missing loyalty_phase_four parameter error message")
        public VerifyV3loyaltyDataResponse validateMissingLoyaltyPhaseFourParamError() {
            String actualMessage = response.jsonPath().getString("message");
            if (actualMessage == null) {
                actualMessage = response.jsonPath().getString("Message");
            }
            softAssertions.assertThat(actualMessage)
                    .describedAs("Error message should indicate missing loyalty_phase_four parameter")
                    .contains("loyalty_phase_four");
            return selfType;
        }

        @Step("Validate missing client_os parameter error message")
        public VerifyV3loyaltyDataResponse validateMissingClientOsParamError() {
            String actualMessage = response.jsonPath().getString("message");
            if (actualMessage == null) {
                actualMessage = response.jsonPath().getString("Message");
            }
            softAssertions.assertThat(actualMessage)
                    .describedAs("Error message should indicate missing client_os parameter")
                    .contains("client_os");
            return selfType;
        }
}

