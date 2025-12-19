package com.rebelfoods.eatsure.utils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.rebelfoods.eatsure.pojo.GenerateOTP;
import com.rebelfoods.eatsure.pojo.VerifyOTP;
import com.rebelfoods.eatsure.pojo.surepoints.SurePointsBreakupResponse;
import com.rebelfoods.eatsure.pojo.surepoints.Brand;
import com.rebelfoods.eatsure.pojo.surepoints.Product;
import com.rebelfoods.eatsure.pojo.surepoints.Customisation;
import com.rebelfoods.eatsure.pojo.surepoints.CustomisationGroup;
import com.rebelfoods.eatsure.pojo.surepoints.Shipment;
import com.rebelfoods.eatsure.pojo.surepoints.ChargeDetails;

public class TestDataBuild extends Utils {

    public GenerateOTP GenerateOTPPayload(String number,String channel){
        GenerateOTP go = new GenerateOTP();

        // set value
        go.setPhone_number(number);
        go.setCountry_code("IND");
        go.setCommunication_channel(channel);
        go.setIs_new_customer(false);
        go.setDialing_code("91");

        return go;
    }

    public VerifyOTP VerifyOTPPayload(String otp) throws IOException {
        VerifyOTP vo = new VerifyOTP();
        vo.setDevice_id(Utils.getGlobalValue("deviceid"));
        vo.setOtp(otp);
        vo.setBrand_id("134");
        vo.setClient_source("13");
        vo.setDialing_code("91");
        vo.setPhone_number(Utils.getGlobalValue("mobile_number"));
        vo.setWhatsapp_opt_in("1");
        vo.setConsent_source("App");

        return vo;
    }

    public SurePointsBreakupResponse surepointBreakup() throws Exception {
        String token = TokenManager.getToken();
        SurePointsBreakupResponse spb = new SurePointsBreakupResponse();
        spb.setIs_auto_applied_coupon_removal(true);

        // ----- Customisation -----
        Customisation customisation = new Customisation();
        customisation.setCustomisation_id(2374);
        customisation.setName("Pizza Puff (Pack of 2)");
        customisation.setPrice(100.0);
        customisation.setOffer_price(0.0);
        customisation.setOffer_price_used(0);
        customisation.setCart_display_price(100.0);
        customisation.setCart_display_offer_price(0.0);
        customisation.setIs_price_validated(false);
        customisation.setIs_available(1);
        customisation.setIs_product_available(false);
        customisation.setIs_back_calculate_tax(0);
        customisation.setTax_category(158);
        customisation.setSwitch_off_msg("");
        customisation.setIs_switched_off(0);
        customisation.setIs_variation(false);

        List<Customisation> customisations = new ArrayList<>();
        customisations.add(customisation);

        // ----- CustomisationGroup -----
        CustomisationGroup group = new CustomisationGroup();
        group.setName("Choose Your Puff");
        group.setCustomisations(customisations);
        group.setGroup_id(111);
        group.setType("standard");

        List<CustomisationGroup> groups = new ArrayList<>();
        groups.add(group);

        // ----- Product -----
        Product product = new Product();
        product.setCart_display_offer_price(0.0);
        product.setCart_display_price(89.0);
        product.setCustomer_id(Long.valueOf(Utils.getGlobalValue("customer_id")));
        product.setCustomisations_groups(groups);
        product.setIs_customizable(1);
        product.setOffer_data(new ArrayList<>());
        product.setOffer_price(0.0);
        product.setOffer_price_used(0);
        product.setOffer_tags(new ArrayList<>());
        product.setPreparation_time(0);
        product.setPrice(89.0);
        product.setProduct_id(468);
        product.setProduct_name("Pizza Puff");
        product.setQuantity(2);
        product.setSure_offer_price(0);
        product.setTimestamp(1764141123506L);
        product.setIs_veg(1);

        List<Product> products = new ArrayList<>();
        products.add(product);

        // ----- Brand -----
        Brand brand = new Brand();
        brand.setBrand_id(125);
        brand.setClient_source_id(10);
        brand.setIs_future_order(0);
        brand.setName("Ovenstory");
        brand.setProduct(products);
        brand.setCombo(new ArrayList<>());
        brand.setSp_applied(0);
        brand.setSp_applied_in_currency(0.0);
        brand.setStore_id(10629);
        brand.setIs_sure_points_applicable(0);
        brand.setTimestamp(1764148786624L);

        List<Brand> brands = new ArrayList<>();
        brands.add(brand);
        spb.setBrands(brands);

        // ----- Shipment -----
        Shipment shipment = new Shipment();
        shipment.setStore_id(10629);
        shipment.setTitle("Delivering");
        shipment.setPdt_label("");
        shipment.setSpecial_instructions("");
        shipment.setIs_available(1);
        shipment.setIs_store_closed(false);

        List<Shipment> shipments = new ArrayList<>();
        shipments.add(shipment);
        spb.setShipments(shipments);

        // ----- Charge Details -----
        ChargeDetails cd = new ChargeDetails();
        cd.setBasket_total_strikethrough_price(0.0);
        cd.setBxgy_savings(0.0);
        cd.setEffective_cart_total_before_discount(396.9);
        cd.setSub_total(378.0);
        cd.setCoupon_cashback(0.0);
        cd.setCoupon_discount(0.0);
        cd.setCredits_applied_value(0.0);
        cd.setDelivery_charges(0.0);
        cd.setDiscounted_packaging_charges(19.0);
        cd.setDiscounted_platform_fee(0.0);
        cd.setEffective_sub_total(378.0);
        cd.setFlat_exclusive_product_savings(0);
        cd.setFp_eligibility_exclusions(0.0);
        cd.setNet_amount(397.0);
        cd.setOrder_total(416.0);
        cd.setOriginal_delivery_charges(59.0);
        cd.setPackaging_charges(49.0);
        cd.setPackaging_charges_without_tax(18.1);
        cd.setPayable_amount(416.0);
        cd.setSavings_percentage(24.0);
        cd.setPlatform_fee(0.0);
        cd.setPlatform_fee_without_tax(0.0);
        cd.setTotal_without_savings(544.0);
        cd.setSure_points_applied_value(0.0);
        cd.setTax_total(18.9);
        cd.setTotal_savings(128.0);
        spb.setCharge_details(cd);

        // ----- Top-level fields -----
        spb.setClient_os("eatsure_android");
        spb.setCountry_code("IND");
        spb.setBrand_specific_credit_used(0);
        spb.setCredit_balance(2000);
        spb.setCustomer_id(Utils.getGlobalValue("customer_id"));
        spb.setDarthvader(token);
        spb.setIs_freebie_enabled(true);
        spb.setNew_version(1);
        spb.setOrder_partner("eatsure");
        spb.setStore_id(10629);
        return spb;
    }
}
