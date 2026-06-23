package com.rebelfoods.eatsure.asserts.mami;

import java.util.List;
import java.util.Map;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class VerifyProductDetailsResponse extends VerifyResponse<VerifyProductDetailsResponse> {

    public VerifyProductDetailsResponse(Response response) {
        super(VerifyProductDetailsResponse.class, response);
    }

    public static VerifyProductDetailsResponse assertThat(Response response) {
        return new VerifyProductDetailsResponse(response);
    }

    @Step("Validate product has required fields")
    public VerifyProductDetailsResponse hasRequiredFields() {
        softAssertions.assertThat((Object) response.jsonPath().get("product_id"))
                .describedAs("product_id")
                .isNotNull();
        softAssertions.assertThat((Object) response.jsonPath().get("product_name"))
                .describedAs("product_name")
                .isNotNull();
        softAssertions.assertThat((Object) response.jsonPath().get("is_veg"))
                .describedAs("is_veg")
                .isNotNull();
        softAssertions.assertThat((Object) response.jsonPath().get("is_available"))
                .describedAs("is_available")
                .isNotNull();
        softAssertions.assertThat((Object) response.jsonPath().get("is_active"))
                .describedAs("is_active")
                .isNotNull();
        softAssertions.assertThat((Object) response.jsonPath().get("price"))
                .describedAs("price")
                .isNotNull();
        softAssertions.assertThat((Object) response.jsonPath().get("store_id"))
                .describedAs("store_id")
                .isNotNull();
        softAssertions.assertThat((Object) response.jsonPath().get("brand_id"))
                .describedAs("brand_id")
                .isNotNull();
        return this;
    }

    @Step("Validate product_id is: {expectedProductId}")
    public VerifyProductDetailsResponse productIdIs(Integer expectedProductId) {

        Object productIdObj = response.jsonPath().get("product_id");
        
        if(productIdObj != null) {

        Integer actualProductId = ((Number) productIdObj).intValue();

        softAssertions.assertThat(actualProductId)
                .describedAs("product_id")
                .isEqualTo(expectedProductId);
        }
        return this;
    }

    @Step("Validate product_name is: {expectedProductName}")
    public VerifyProductDetailsResponse productNameIs(String expectedProductName) {
        softAssertions.assertThat(response.jsonPath().getString("product_name"))
                .describedAs("product_name")
                .isEqualTo(expectedProductName);
        return this;
    }

    @Step("Validate brand_id is: {expectedBrandId}")
    public VerifyProductDetailsResponse brandIdIs(Integer expectedBrandId) {
        softAssertions.assertThat(response.jsonPath().getInt("brand_id"))
                .describedAs("brand_id")
                .isEqualTo(expectedBrandId);
        return this;
    }

    @Step("Validate store_id is: {expectedStoreId}")
    public VerifyProductDetailsResponse storeIdIs(Integer expectedStoreId) {
        softAssertions.assertThat(response.jsonPath().getInt("store_id"))
                .describedAs("store_id")
                .isEqualTo(expectedStoreId);
        return this;
    }

    @Step("Validate is_veg is: {expectedIsVeg}")
    public VerifyProductDetailsResponse isVegIs(Integer expectedIsVeg) {

        Object isVegObj = response.jsonPath().get("is_veg");

        if(isVegObj != null) {
            Integer actualIsVeg = ((Number) isVegObj).intValue();
            softAssertions.assertThat(actualIsVeg)
                    .describedAs("is_veg")
                    .isEqualTo(expectedIsVeg);
        }
        return this;
    }

    @Step("Validate is_available is: {expectedIsAvailable}")
    public VerifyProductDetailsResponse isAvailableIs(Integer expectedIsAvailable) {
        softAssertions.assertThat(response.jsonPath().getInt("is_available"))
                .describedAs("is_available")
                .isEqualTo(expectedIsAvailable);
        return this;
    }

    @Step("Validate is_active is: {expectedIsActive}")
    public VerifyProductDetailsResponse isActiveIs(Integer expectedIsActive) {

        Object isActiveObj = response.jsonPath().get("is_active");
        
        if(isActiveObj != null) {
            Integer actualIsActive = ((Number) isActiveObj).intValue();
            softAssertions.assertThat(actualIsActive)
                    .describedAs("is_active")
                    .isEqualTo(expectedIsActive);
        }
        return this;
    }

    @Step("Validate price is: {expectedPrice}")
    public VerifyProductDetailsResponse priceIs(Integer expectedPrice) {
        Object priceObj = response.jsonPath().get("price");
        
        if(priceObj != null) {
            Integer actualPrice = ((Number) priceObj).intValue();
            softAssertions.assertThat(actualPrice)
                    .describedAs("price")
                    .isEqualTo(expectedPrice);
        }
        return this;
    }

    @Step("Validate price is greater than or equal to 0")
    public VerifyProductDetailsResponse priceIsValid() {
        Object priceObj = response.jsonPath().get("price");
        softAssertions.assertThat(priceObj)
                .describedAs("price should not be null")
                .isNotNull();
        softAssertions.assertThat(((Number) priceObj).intValue())
                .describedAs("price")
                .isGreaterThanOrEqualTo(0);
        return this;
    }

    @Step("Validate is_veg field is 0 or 1")
    public VerifyProductDetailsResponse isVegIsValid() {
        Object isVeg = response.jsonPath().get("is_veg");
        softAssertions.assertThat(isVeg)
                .describedAs("is_veg should not be null")
                .isNotNull();
        softAssertions.assertThat(((Number) isVeg).intValue())
                .describedAs("is_veg")
                .isIn(0, 1);
        return this;
    }

    @Step("Validate is_available field is 0 or 1")
    public VerifyProductDetailsResponse isAvailableIsValid() {
        Object isAvailable = response.jsonPath().get("is_available");
        softAssertions.assertThat(isAvailable)
                .describedAs("is_available should not be null")
                .isNotNull();
        softAssertions.assertThat(((Number) isAvailable).intValue())
                .describedAs("is_available")
                .isIn(0, 1);
        return this;
    }

    @Step("Validate is_active field is 0 or 1")
    public VerifyProductDetailsResponse isActiveIsValid() {
        Object isActive = response.jsonPath().get("is_active");
        softAssertions.assertThat(isActive)
                .describedAs("is_active should not be null")
                .isNotNull();
        softAssertions.assertThat(((Number) isActive).intValue())
                .describedAs("is_active")
                .isIn(0, 1);
        return this;
    }

    @Step("Validate rating is: {expectedRating}")
    public VerifyProductDetailsResponse ratingIs(Double expectedRating) {

    Object ratingObj = response.jsonPath().get("rating");

    if (ratingObj != null) {
        Double actualRating = ((Number) ratingObj).doubleValue();

        softAssertions.assertThat(actualRating)
                .as("rating")
                .isEqualTo(expectedRating);
    }

    return this;
}

    @Step("Validate details object is present")
    public VerifyProductDetailsResponse hasDetailsObject() {
        Map<String, Object> details = response.jsonPath().getMap("details");
        softAssertions.assertThat(details)
                .describedAs("details object")
                .isNotNull();
        return this;
    }

    @Step("Validate brand_details object is present")
    public VerifyProductDetailsResponse hasBrandDetailsObject() {
        Map<String, Object> brandDetails = response.jsonPath().getMap("brand_details");
        softAssertions.assertThat(brandDetails)
                .describedAs("brand_details object")
                .isNotNull();
        return this;
    }

    @Step("Validate brand_details.brand_name is: {expectedBrandName}")
    public VerifyProductDetailsResponse brandNameIs(String expectedBrandName) {
        softAssertions.assertThat(response.jsonPath().getString("brand_details.brand_name"))
                .describedAs("brand_details.brand_name")
                .isEqualTo(expectedBrandName);
        return this;
    }

    @Step("Validate brand_details.brand_id is: {expectedBrandId}")
    public VerifyProductDetailsResponse brandDetailsBrandIdIs(Integer expectedBrandId) {
        softAssertions.assertThat(response.jsonPath().getInt("brand_details.brand_id"))
                .describedAs("brand_details.brand_id")
                .isEqualTo(expectedBrandId);
        return this;
    }

    @Step("Validate promo_tags array is present")
    public VerifyProductDetailsResponse hasPromoTagsArray() {
        softAssertions.assertThat((Object) response.jsonPath().get("promo_tags"))
                .describedAs("promo_tags array")
                .isNotNull();
        return this;
    }

    @Step("Validate promo_tags array is not empty")
    public VerifyProductDetailsResponse promoTagsArrayIsNotEmpty() {
        List<Object> promoTags = response.jsonPath().getList("promo_tags");
        softAssertions.assertThat(promoTags)
                .describedAs("promo_tags array")
                .isNotNull()
                .isNotEmpty();
        return this;
    }

    @Step("Validate offer_tags array is present")
    public VerifyProductDetailsResponse hasOfferTagsArray() {
        softAssertions.assertThat((Object) response.jsonPath().get("offer_tags"))
                .describedAs("offer_tags array")
                .isNotNull();
        return this;
    }

    @Step("Validate error message contains: {expectedErrorMessage}")
    public VerifyProductDetailsResponse hasErrorMessage(String expectedErrorMessage) {
        softAssertions.assertThat(response.jsonPath().getString("message"))
                .describedAs("error message")
                .isNotNull()
                .contains(expectedErrorMessage);
        return this;
    }

}
