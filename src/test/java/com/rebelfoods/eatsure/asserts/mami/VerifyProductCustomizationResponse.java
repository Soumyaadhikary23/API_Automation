package com.rebelfoods.eatsure.asserts.mami;

import java.util.List;
import java.util.Map;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class VerifyProductCustomizationResponse extends VerifyResponse<VerifyProductCustomizationResponse> {

    public VerifyProductCustomizationResponse(Response response) {
        super(VerifyProductCustomizationResponse.class, response);
    }

    public static VerifyProductCustomizationResponse assertThat(Response response) {
        return new VerifyProductCustomizationResponse(response);
    }

    @Step("Validate response time is less than {expectedTime} ms")
    public VerifyProductCustomizationResponse responseTimeIsLessThan(long expectedTime) {
        softAssertions.assertThat(response.getTime())
                .describedAs("response_time")
                .isLessThan(expectedTime);
        return this;
    }

    @Step("Validate customisations_groups array is present")
    public VerifyProductCustomizationResponse hasCustomisationsGroupsArray() {
        List<Object> customisationsGroups = response.jsonPath().getList("customisations_groups");
        softAssertions.assertThat(customisationsGroups)
                .describedAs("customisations_groups array")
                .isNotNull();
        return this;
    }

    @Step("Validate personalized_customization array is present")
    public VerifyProductCustomizationResponse hasPersonalizedCustomizationArray() {
        List<Object> personalizedCustomization = response.jsonPath().getList("personalized_customization");
        softAssertions.assertThat(personalizedCustomization)
                .describedAs("personalized_customization array")
                .isNotNull();
        return this;
    }

    @Step("Validate child_customization_groups array is present")
    public VerifyProductCustomizationResponse hasChildCustomizationGroupsArray() {
        List<Object> childCustomizationGroups = response.jsonPath().getList("child_customization_groups");
        softAssertions.assertThat(childCustomizationGroups)
                .describedAs("child_customization_groups array")
                .isNotNull();
        return this;
    }

    @Step("Validate customisations_groups count: {expectedCount}")
    public VerifyProductCustomizationResponse customisationsGroupsCountIs(Integer expectedCount) {
        List<Object> customisationsGroups = response.jsonPath().getList("customisations_groups");
        softAssertions.assertThat(customisationsGroups)
                .describedAs("customisations_groups count")
                .hasSize(expectedCount);
        return this;
    }

    @Step("Validate personalized_customization count: {expectedCount}")
    public VerifyProductCustomizationResponse personalizedCustomizationCountIs(Integer expectedCount) {
        List<Object> personalizedCustomization = response.jsonPath().getList("personalized_customization");
        softAssertions.assertThat(personalizedCustomization)
                .describedAs("personalized_customization count")
                .hasSize(expectedCount);
        return this;
    }

    @Step("Validate child_customization_groups count: {expectedCount}")
    public VerifyProductCustomizationResponse childCustomizationGroupsCountIs(Integer expectedCount) {
        List<Object> childCustomizationGroups = response.jsonPath().getList("child_customization_groups");
        softAssertions.assertThat(childCustomizationGroups)
                .describedAs("child_customization_groups count")
                .hasSize(expectedCount);
        return this;
    }

    @Step("Validate first child customization group name is: {expectedName}")
    public VerifyProductCustomizationResponse firstChildCustomizationGroupNameIs(String expectedName) {
        String actualName = response.jsonPath().getString("child_customization_groups[0].name");
        softAssertions.assertThat(actualName)
                .describedAs("child_customization_groups[0].name")
                .isEqualTo(expectedName);
        return this;
    }

    @Step("Validate first child customization group min_selection: {expectedMinSelection}")
    public VerifyProductCustomizationResponse firstChildCustomizationGroupMinSelectionIs(Integer expectedMinSelection) {
        Integer actualMinSelection = response.jsonPath().getInt("child_customization_groups[0].min_selection");
        softAssertions.assertThat(actualMinSelection)
                .describedAs("child_customization_groups[0].min_selection")
                .isEqualTo(expectedMinSelection);
        return this;
    }

    @Step("Validate first child customization group max_selection: {expectedMaxSelection}")
    public VerifyProductCustomizationResponse firstChildCustomizationGroupMaxSelectionIs(Integer expectedMaxSelection) {
        Integer actualMaxSelection = response.jsonPath().getInt("child_customization_groups[0].max_selection");
        softAssertions.assertThat(actualMaxSelection)
                .describedAs("child_customization_groups[0].max_selection")
                .isEqualTo(expectedMaxSelection);
        return this;
    }

    @Step("Validate first customization name is: {expectedName}")
    public VerifyProductCustomizationResponse firstCustomizationNameIs(String expectedName) {
        String actualName = response.jsonPath().getString("child_customization_groups[0].customisations[0].name");
        softAssertions.assertThat(actualName)
                .describedAs("child_customization_groups[0].customisations[0].name")
                .isEqualTo(expectedName);
        return this;
    }

    @Step("Validate first customization price is: {expectedPrice}")
    public VerifyProductCustomizationResponse firstCustomizationPriceIs(Double expectedPrice) {
        Double actualPrice = response.jsonPath().getDouble("child_customization_groups[0].customisations[0].price");
        softAssertions.assertThat(actualPrice)
                .describedAs("child_customization_groups[0].customisations[0].price")
                .isEqualTo(expectedPrice);
        return this;
    }

    @Step("Validate first customization is_veg: {expectedIsVeg}")
    public VerifyProductCustomizationResponse firstCustomizationIsVegIs(Integer expectedIsVeg) {
        Integer actualIsVeg = response.jsonPath().getInt("child_customization_groups[0].customisations[0].is_veg");
        softAssertions.assertThat(actualIsVeg)
                .describedAs("child_customization_groups[0].customisations[0].is_veg")
                .isEqualTo(expectedIsVeg);
        return this;
    }

    @Step("Validate child customization groups have required fields")
    public VerifyProductCustomizationResponse childCustomizationGroupsHaveRequiredFields() {
        List<Map<String, Object>> childGroups = response.jsonPath().getList("child_customization_groups");
        if (childGroups == null || childGroups.isEmpty()) {
            return this;
        }

        for (int i = 0; i < childGroups.size(); i++) {
            Map<String, Object> group = childGroups.get(i);
            softAssertions.assertThat(group.get("id"))
                    .describedAs("child_customization_groups[" + i + "].id")
                    .isNotNull();
            softAssertions.assertThat(group.get("product_category_id"))
                    .describedAs("child_customization_groups[" + i + "].product_category_id")
                    .isNotNull();
            softAssertions.assertThat(group.get("group_id"))
                    .describedAs("child_customization_groups[" + i + "].group_id")
                    .isNotNull();
            softAssertions.assertThat(group.get("name"))
                    .describedAs("child_customization_groups[" + i + "].name")
                    .isNotNull();
            softAssertions.assertThat(group.get("min_selection"))
                    .describedAs("child_customization_groups[" + i + "].min_selection")
                    .isNotNull();
            softAssertions.assertThat(group.get("max_selection"))
                    .describedAs("child_customization_groups[" + i + "].max_selection")
                    .isNotNull();
            softAssertions.assertThat(group.get("sequence"))
                    .describedAs("child_customization_groups[" + i + "].sequence")
                    .isNotNull();
            softAssertions.assertThat(group.get("type"))
                    .describedAs("child_customization_groups[" + i + "].type")
                    .isNotNull();
        }
        return this;
    }

    @Step("Validate customizations have required fields")
    public VerifyProductCustomizationResponse customizationsHaveRequiredFields() {
        List<Map<String, Object>> childGroups = response.jsonPath().getList("child_customization_groups");
        if (childGroups == null || childGroups.isEmpty()) {
            return this;
        }

        for (int g = 0; g < childGroups.size(); g++) {
            List<Map<String, Object>> customizations = response.jsonPath()
                    .getList("child_customization_groups[" + g + "].customisations");
            if (customizations == null || customizations.isEmpty()) {
                continue;
            }

            for (int c = 0; c < customizations.size(); c++) {
                Map<String, Object> customization = customizations.get(c);
                softAssertions.assertThat(customization.get("customisation_id"))
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].customisation_id")
                        .isNotNull();
                softAssertions.assertThat(customization.get("name"))
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].name")
                        .isNotNull();
                softAssertions.assertThat(customization.get("price"))
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].price")
                        .isNotNull();
                softAssertions.assertThat(customization.get("offer_price"))
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].offer_price")
                        .isNotNull();
                softAssertions.assertThat(customization.get("is_veg"))
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].is_veg")
                        .isNotNull();
                softAssertions.assertThat(customization.get("product_code"))
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].product_code")
                        .isNotNull();
                softAssertions.assertThat(customization.get("menu_specific_code"))
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].menu_specific_code")
                        .isNotNull();
                softAssertions.assertThat(customization.get("preparation_time"))
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].preparation_time")
                        .isNotNull();
                softAssertions.assertThat(customization.get("sequence"))
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].sequence")
                        .isNotNull();
                softAssertions.assertThat(customization.get("classification"))
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].classification")
                        .isNotNull();
                softAssertions.assertThat(customization.get("type"))
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].type")
                        .isNotNull();
            }
        }
        return this;
    }

    @Step("Validate all customization prices are greater than or equal to 0")
    public VerifyProductCustomizationResponse allCustomizationPricesAreValid() {
        List<Map<String, Object>> childGroups = response.jsonPath().getList("child_customization_groups");
        if (childGroups == null || childGroups.isEmpty()) {
            return this;
        }

        for (int g = 0; g < childGroups.size(); g++) {
            List<Map<String, Object>> customizations = response.jsonPath()
                    .getList("child_customization_groups[" + g + "].customisations");
            if (customizations == null || customizations.isEmpty()) {
                continue;
            }

            for (int c = 0; c < customizations.size(); c++) {
                Object priceObj = customizations.get(c).get("price");
                softAssertions.assertThat(priceObj)
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].price should not be null")
                        .isNotNull();
                softAssertions.assertThat(((Number) priceObj).doubleValue())
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].price")
                        .isGreaterThanOrEqualTo(0.0);
            }
        }
        return this;
    }

    @Step("Validate all customization is_veg flags are 0 or 1")
    public VerifyProductCustomizationResponse allCustomizationIsVegFlagsAreValid() {
        List<Map<String, Object>> childGroups = response.jsonPath().getList("child_customization_groups");
        if (childGroups == null || childGroups.isEmpty()) {
            return this;
        }

        for (int g = 0; g < childGroups.size(); g++) {
            List<Map<String, Object>> customizations = response.jsonPath()
                    .getList("child_customization_groups[" + g + "].customisations");
            if (customizations == null || customizations.isEmpty()) {
                continue;
            }

            for (int c = 0; c < customizations.size(); c++) {
                Object isVeg = customizations.get(c).get("is_veg");
                softAssertions.assertThat(isVeg)
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].is_veg should not be null")
                        .isNotNull();
                softAssertions.assertThat(((Number) isVeg).intValue())
                        .describedAs("child_customization_groups[" + g + "].customisations[" + c + "].is_veg")
                        .isIn(0, 1);
            }
        }
        return this;
    }

    @Step("Validate error code: {expectedErrorCode}")
    public VerifyProductCustomizationResponse hasBusinessErrorCode(Integer expectedErrorCode) {
        softAssertions.assertThat((Object) response.jsonPath().get("error_code"))
                .describedAs("error_code")
                .isNotNull();
        softAssertions.assertThat(response.jsonPath().getInt("error_code"))
                .describedAs("error_code")
                .isEqualTo(expectedErrorCode);
        return this;
    }

    @Step("Validate error message contains: {expectedErrorMessage}")
    public VerifyProductCustomizationResponse hasBusinessErrorMessage(String expectedErrorMessage) {
        softAssertions.assertThat(response.jsonPath().getString("message"))
                .describedAs("error message")
                .isNotNull()
                .contains(expectedErrorMessage);
        return this;
    }

}
