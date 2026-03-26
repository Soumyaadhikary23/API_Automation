package com.rebelfoods.eatsure.asserts.mami;

import java.util.List;
import java.util.Map;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class VerifyGetProductsResponse extends VerifyResponse<VerifyGetProductsResponse> {

    public VerifyGetProductsResponse(Response response) {
        super(VerifyGetProductsResponse.class, response);
    }

    public static VerifyGetProductsResponse assertThat(Response response) {
        return new VerifyGetProductsResponse(response);
    }

    @Step("Validate response time is less than {expectedTime} ms")
    public VerifyGetProductsResponse responseTimeIsLessThan(long expectedTime) {
        softAssertions.assertThat(response.getTime())
                .describedAs("response_time")
                .isLessThan(expectedTime);
        return this;
    }

    @Step("Validate collections array is not null and not empty")
    public VerifyGetProductsResponse collectionsArrayIsNotEmpty() {
        List<Object> collections = response.jsonPath().getList("collections");
        softAssertions.assertThat(collections)
                .describedAs("collections array")
                .isNotNull()
                .isNotEmpty();
        return this;
    }

    @Step("Validate collection has collection_id, collection_name, sequence, and is_elite fields")
    public VerifyGetProductsResponse collectionsHaveRequiredFields() {
        List<Map<String, Object>> collections = response.jsonPath().getList("collections");
        softAssertions.assertThat(collections)
                .describedAs("collections array")
                .isNotNull()
                .isNotEmpty();

        for (int i = 0; i < collections.size(); i++) {
            Map<String, Object> collection = collections.get(i);
            softAssertions.assertThat(collection.get("collection_id"))
                    .describedAs("collections[" + i + "].collection_id")
                    .isNotNull();
            softAssertions.assertThat(collection.get("collection_name"))
                    .describedAs("collections[" + i + "].collection_name")
                    .isNotNull();
            softAssertions.assertThat(collection.get("sequence"))
                    .describedAs("collections[" + i + "].sequence")
                    .isNotNull();
            softAssertions.assertThat(collection.get("is_elite"))
                    .describedAs("collections[" + i + "].is_elite")
                    .isNotNull();
        }
        return this;
    }

    @Step("Validate first collection name is: {expectedName}")
    public VerifyGetProductsResponse firstCollectionNameIs(String expectedName) {
        String actualName = response.jsonPath().getString("collections[0].collection_name");
        softAssertions.assertThat(actualName)
                .describedAs("collections[0].collection_name")
                .isEqualTo(expectedName);
        return this;
    }

    @Step("Validate products exist in first collection")
    public VerifyGetProductsResponse firstCollectionHasProducts() {
        List<Object> products = response.jsonPath().getList("collections[0].products");
        softAssertions.assertThat(products)
                .describedAs("collections[0].products")
                .isNotNull()
                .isNotEmpty();
        return this;
    }

    @Step("Validate products have required fields (product_id, product_name, price, store_id, brand_id)")
    public VerifyGetProductsResponse productsHaveRequiredFields() {
        List<Map<String, Object>> products = response.jsonPath().getList("collections[0].products");
        softAssertions.assertThat(products)
                .describedAs("collections[0].products")
                .isNotNull()
                .isNotEmpty();

        for (int i = 0; i < products.size(); i++) {
            Map<String, Object> product = products.get(i);
            softAssertions.assertThat(product.get("product_id"))
                    .describedAs("product[" + i + "].product_id")
                    .isNotNull();
            softAssertions.assertThat(product.get("product_name"))
                    .describedAs("product[" + i + "].product_name")
                    .isNotNull();
            softAssertions.assertThat(product.get("price"))
                    .describedAs("product[" + i + "].price")
                    .isNotNull();
            softAssertions.assertThat(product.get("store_id"))
                    .describedAs("product[" + i + "].store_id")
                    .isNotNull();
            softAssertions.assertThat(product.get("brand_id"))
                    .describedAs("product[" + i + "].brand_id")
                    .isNotNull();
        }
        return this;
    }

    @Step("Validate all products have store_id: {expectedStoreId}")
    public VerifyGetProductsResponse allProductsHaveStoreId(Integer expectedStoreId) {
        List<Map<String, Object>> collections = response.jsonPath().getList("collections");
        for (int c = 0; c < collections.size(); c++) {
            List<Map<String, Object>> products = response.jsonPath()
                    .getList("collections[" + c + "].products");
            if (products == null || products.isEmpty()) {
                continue;
            }
            for (int p = 0; p < products.size(); p++) {
                softAssertions.assertThat(products.get(p).get("store_id"))
                        .describedAs("collections[" + c + "].products[" + p + "].store_id")
                        .isEqualTo(expectedStoreId);
            }
        }
        return this;
    }

    @Step("Validate all products have brand_id: {expectedBrandId}")
    public VerifyGetProductsResponse allProductsHaveBrandId(Integer expectedBrandId) {
        List<Map<String, Object>> collections = response.jsonPath().getList("collections");
        for (int c = 0; c < collections.size(); c++) {
            List<Map<String, Object>> products = response.jsonPath()
                    .getList("collections[" + c + "].products");
            if (products == null || products.isEmpty()) {
                continue;
            }
            for (int p = 0; p < products.size(); p++) {
                softAssertions.assertThat(products.get(p).get("brand_id"))
                        .describedAs("collections[" + c + "].products[" + p + "].brand_id")
                        .isEqualTo(expectedBrandId);
            }
        }
        return this;
    }

    @Step("Validate all products have brand_name: {expectedBrandName}")
    public VerifyGetProductsResponse allProductsHaveBrandName(String expectedBrandName) {
        List<Map<String, Object>> collections = response.jsonPath().getList("collections");
        for (int c = 0; c < collections.size(); c++) {
            List<Map<String, Object>> products = response.jsonPath()
                    .getList("collections[" + c + "].products");
            if (products == null || products.isEmpty()) {
                continue;
            }
            for (int p = 0; p < products.size(); p++) {
                softAssertions.assertThat(products.get(p).get("brand_name"))
                        .describedAs("collections[" + c + "].products[" + p + "].brand_name")
                        .isEqualTo(expectedBrandName);
            }
        }
        return this;
    }

    @Step("Validate products have price greater than or equal to 0")
    public VerifyGetProductsResponse productsHaveValidPrices() {
        List<Map<String, Object>> products = response.jsonPath().getList("collections[0].products");
        softAssertions.assertThat(products)
                .describedAs("collections[0].products should not be null - ensure test-data uses store/brand with non-null products")
                .isNotNull()
                .isNotEmpty();
        for (int i = 0; i < products.size(); i++) {
            Object priceObj = products.get(i).get("price");
            softAssertions.assertThat(priceObj)
                    .describedAs("product[" + i + "].price should not be null")
                    .isNotNull();
            softAssertions.assertThat(((Number) priceObj).intValue())
                    .describedAs("product[" + i + "].price")
                    .isGreaterThanOrEqualTo(0);
        }
        return this;
    }

    @Step("Validate products have is_veg field as 0 or 1")
    public VerifyGetProductsResponse productsHaveValidVegFlag() {
        List<Map<String, Object>> products = response.jsonPath().getList("collections[0].products");
        softAssertions.assertThat(products)
                .describedAs("collections[0].products should not be null - ensure test-data uses store/brand with non-null products")
                .isNotNull()
                .isNotEmpty();
        for (int i = 0; i < products.size(); i++) {
            Object isVeg = products.get(i).get("is_veg");
            softAssertions.assertThat(isVeg)
                    .describedAs("product[" + i + "].is_veg should not be null")
                    .isNotNull();
            softAssertions.assertThat(((Number) isVeg).intValue())
                    .describedAs("product[" + i + "].is_veg")
                    .isIn(0, 1);
        }
        return this;
    }

    @Step("Validate products have is_available field as 0 or 1")
    public VerifyGetProductsResponse productsHaveValidAvailabilityFlag() {
        List<Map<String, Object>> products = response.jsonPath().getList("collections[0].products");
        softAssertions.assertThat(products)
                .describedAs("collections[0].products should not be null - ensure test-data uses store/brand with non-null products")
                .isNotNull()
                .isNotEmpty();
        for (int i = 0; i < products.size(); i++) {
            Object isAvailable = products.get(i).get("is_available");
            softAssertions.assertThat(isAvailable)
                    .describedAs("product[" + i + "].is_available should not be null")
                    .isNotNull();
            softAssertions.assertThat(((Number) isAvailable).intValue())
                    .describedAs("product[" + i + "].is_available")
                    .isIn(0, 1);
        }
        return this;
    }

    @Step("Validate products have is_active field as 0 or 1")
    public VerifyGetProductsResponse productsHaveValidActiveFlag() {
        List<Map<String, Object>> products = response.jsonPath().getList("collections[0].products");
        softAssertions.assertThat(products)
                .describedAs("collections[0].products should not be null - ensure test-data uses store/brand with non-null products")
                .isNotNull()
                .isNotEmpty();
        for (int i = 0; i < products.size(); i++) {
            Object isActive = products.get(i).get("is_active");
            softAssertions.assertThat(isActive)
                    .describedAs("product[" + i + "].is_active should not be null")
                    .isNotNull();
            softAssertions.assertThat(((Number) isActive).intValue())
                    .describedAs("product[" + i + "].is_active")
                    .isIn(0, 1);
        }
        return this;
    }

    @Step("Validate sub_categories: expected={expectedSubCategories}")
    @SuppressWarnings("unchecked")
    public VerifyGetProductsResponse verifySubCategories(boolean expectedSubCategories) {
        List<Map<String, Object>> collections = response.jsonPath().getList("collections");
        softAssertions.assertThat(collections)
                .describedAs("collections should not be null/empty - ensure test-data uses store/brand with non-null response")
                .isNotNull()
                .isNotEmpty();
        List<Integer> indicesWithSubCats = new java.util.ArrayList<>();
        for (int c = 0; c < collections.size(); c++) {
            Object subCatsObj = collections.get(c).get("sub_categories");
            if (subCatsObj instanceof List && !((List<?>) subCatsObj).isEmpty()) {
                indicesWithSubCats.add(c);
            }
        }
        if (expectedSubCategories) {
            softAssertions.assertThat(indicesWithSubCats)
                    .describedAs("at least one collection should have sub_categories - ensure test-data uses store/brand with sub_categories")
                    .isNotEmpty();
            for (int c : indicesWithSubCats) {
                List<Map<String, Object>> subCats = (List<Map<String, Object>>) collections.get(c).get("sub_categories");
                for (int s = 0; s < subCats.size(); s++) {
                    Map<String, Object> subCat = subCats.get(s);
                    softAssertions.assertThat(subCat.get("id"))
                            .describedAs("collections[" + c + "].sub_categories[" + s + "].id")
                            .isNotNull();
                    softAssertions.assertThat(subCat.get("name"))
                            .describedAs("collections[" + c + "].sub_categories[" + s + "].name")
                            .isNotNull();
                    softAssertions.assertThat(subCat.get("sequence"))
                            .describedAs("collections[" + c + "].sub_categories[" + s + "].sequence")
                            .isNotNull();
                }
            }
        } else {
            softAssertions.assertThat(indicesWithSubCats)
                    .describedAs("no collection should have sub_categories")
                    .isEmpty();
        }
        return this;
    }

    @Step("Validate share object is present")
    public VerifyGetProductsResponse hasShareObject() {
        Map<String, Object> share = response.jsonPath().getMap("share");
        softAssertions.assertThat(share)
                .describedAs("share object")
                .isNotNull();
        softAssertions.assertThat(share.get("share_message"))
                .describedAs("share.share_message")
                .isNotNull();
        return this;
    }

    @Step("Validate show_banner_image field is present")
    public VerifyGetProductsResponse hasShowBannerImage() {
        Object showBanner = response.jsonPath().get("show_banner_image");
        softAssertions.assertThat(showBanner)
                .describedAs("show_banner_image")
                .isNotNull();
        return this;
    }

    @Step("Validate safety_section is present with content")
    public VerifyGetProductsResponse hasSafetySection() {
        Map<String, Object> safetySection = response.jsonPath().getMap("safety_section");
        softAssertions.assertThat(safetySection)
                .describedAs("safety_section")
                .isNotNull();
        List<Object> safetyContent = response.jsonPath().getList("safety_section.safety_content");
        softAssertions.assertThat(safetyContent)
                .describedAs("safety_section.safety_content")
                .isNotNull()
                .isNotEmpty();
        return this;
    }

    @Step("Validate products have details object")
    public VerifyGetProductsResponse productsHaveDetailsObject() {
        List<Map<String, Object>> products = response.jsonPath().getList("collections[0].products");
        softAssertions.assertThat(products)
                .describedAs("collections[0].products should not be null - ensure test-data uses store/brand with non-null products")
                .isNotNull()
                .isNotEmpty();
        for (int i = 0; i < products.size(); i++) {
            softAssertions.assertThat(products.get(i).get("details"))
                    .describedAs("product[" + i + "].details")
                    .isNotNull();
        }
        return this;
    }

    @Step("Validate products have display_price equal to price")
    public VerifyGetProductsResponse productsDisplayPriceMatchesPrice() {
        List<Map<String, Object>> products = response.jsonPath().getList("collections[0].products");
        softAssertions.assertThat(products)
                .describedAs("collections[0].products should not be null - ensure test-data uses store/brand with non-null products")
                .isNotNull()
                .isNotEmpty();
        for (int i = 0; i < products.size(); i++) {
            Object price = products.get(i).get("price");
            Object displayPrice = products.get(i).get("display_price");
            softAssertions.assertThat(displayPrice)
                    .describedAs("product[" + i + "].display_price matches price")
                    .isEqualTo(price);
        }
        return this;
    }

    @Step("Validate products have product_code field")
    public VerifyGetProductsResponse productsHaveProductCode() {
        List<Map<String, Object>> products = response.jsonPath().getList("collections[0].products");
        softAssertions.assertThat(products)
                .describedAs("collections[0].products should not be null - ensure test-data uses store/brand with non-null products")
                .isNotNull()
                .isNotEmpty();
        for (int i = 0; i < products.size(); i++) {
            softAssertions.assertThat(products.get(i).get("product_code"))
                    .describedAs("product[" + i + "].product_code")
                    .isNotNull();
        }
        return this;
    }

    @Step("Validate error code: {expectedErrorCode}")
    public VerifyGetProductsResponse hasBusinessErrorCode(Integer expectedErrorCode) {
        softAssertions.assertThat((Object) response.jsonPath().get("error_code"))
                .describedAs("error_code")
                .isNotNull();
        softAssertions.assertThat(response.jsonPath().getInt("error_code"))
                .describedAs("error_code")
                .isEqualTo(expectedErrorCode);
        return this;
    }

    @Step("Validate error message contains: {expectedErrorMessage}")
    public VerifyGetProductsResponse hasBusinessErrorMessage(String expectedErrorMessage) {
        softAssertions.assertThat(response.jsonPath().getString("message"))
                .describedAs("error message")
                .isNotNull()
                .contains(expectedErrorMessage);
        return this;
    }

    @Step("Validate collections have combos array")
    public VerifyGetProductsResponse collectionsHaveCombosArray() {
        List<Map<String, Object>> collections = response.jsonPath().getList("collections");
        softAssertions.assertThat(collections)
                .describedAs("collections should not be null/empty - ensure test-data uses store/brand with non-null response")
                .isNotNull()
                .isNotEmpty();
        for (int i = 0; i < collections.size(); i++) {
            softAssertions.assertThat(collections.get(i).containsKey("combos")
                    || (collections.get(i).containsKey("sub_categories")))
                    .describedAs("collections[" + i + "] has combos or sub_categories")
                    .isTrue();
        }
        return this;
    }

    @Step("Validate products have promo_tags array")
    public VerifyGetProductsResponse productsHavePromoTagsArray() {
        List<Map<String, Object>> products = response.jsonPath().getList("collections[0].products");
        softAssertions.assertThat(products)
                .describedAs("collections[0].products should not be null - ensure test-data uses store/brand with non-null products")
                .isNotNull()
                .isNotEmpty();
        for (int i = 0; i < products.size(); i++) {
            softAssertions.assertThat(products.get(i).containsKey("promo_tags"))
                    .describedAs("product[" + i + "] has promo_tags key")
                    .isTrue();
        }
        return this;
    }

    @Step("Validate products have offer_tags array")
    public VerifyGetProductsResponse productsHaveOfferTagsArray() {
        List<Map<String, Object>> products = response.jsonPath().getList("collections[0].products");
        softAssertions.assertThat(products)
                .describedAs("collections[0].products should not be null - ensure test-data uses store/brand with non-null products")
                .isNotNull()
                .isNotEmpty();
        for (int i = 0; i < products.size(); i++) {
            softAssertions.assertThat(products.get(i).containsKey("offer_tags"))
                    .describedAs("product[" + i + "] has offer_tags key")
                    .isTrue();
        }
        return this;
    }

}
