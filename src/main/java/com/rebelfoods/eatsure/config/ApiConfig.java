/**
 * @author: karan.sonkar@rebelfoods.com
 * @created: 08/01/2026
 * @project: Eatsure API QA Automation
 */
package com.rebelfoods.eatsure.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "system:env",
        "file:${user.dir}/src/test/resources/api.properties",
})
public interface ApiConfig extends Config {

    @Key("v4")
    String v4();

    @Key("v1")
    String v1();

    @Key("GET_STORE_DATA")
    String getStoreData();
    
    @Key("anakin")
    String anakin();

    @Key("v3")
    String v3();

    @Key("mami")
    String mami();

    @Key("cart")
    String cart();

    @Key("GET_PRODUCTS")
    String getProducts();

    @Key("products")
    String products();

    @Key("GET_PRODUCT_DETAILS")
    String getProductDetails();

    @Key("GET_PRODUCT_CUSTOMIZATION")
    String getProductCustomization();

    @Key("GET_CANCELLATION_POLICY")
    String getCancellationPolicy();

    @Key("CLEAR_CART")
    String getClearCart();

    @Key("customer")
    String customer();

    @Key("store")
    String store();

    @Key("GENERATE_OTP")
    String generateOtp();

    @Key("VERIFY_OTP")
    String verifyOtp();

    @Key("GET_EATSURE_BRANDS_WITH_INFO")
    String getEatsureBrandsWithInfo();

    @Key("v3_loyalty")
    String v3_loyalty();


    @Key("GET_ALL_ADDRESSES")
    String getAllAddresses();

    @Key("GET_D2C_BRAND_CONFIG")
    String getD2CBrandConfig();
    
    @Key("FREE_PRODUCTS_WITH_CATEGORIES")
    String freeProductsWithCategories();

    @Key("ORDER_HISTORY")
    String orderHistory();

    @Key("STOREFRONT")
    String storefront();

    @Key("GET_MASTER_CONFIG")
    String getMasterConfig();

    @Key("GET_CUSTOMER_ALL_DETAILS")
    String getCustomerAllDetails();

}

