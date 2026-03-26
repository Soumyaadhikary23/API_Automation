# API Test Automation Request Template

Use this template to request API test automation. Simply fill in the cURL command and sample response, then paste this entire content to the LLM.

---

## Request

Need to automate API tests for below cURL, pasting sample response as well below. Follow guideline set in @[.windsurf/workflows/add-api-tests.md]

### cURL Command
```bash
[PASTE YOUR CURL COMMAND HERE]

Example:
curl --location --request GET 'https://thanos.qa.faasos.io/v3/products/get_details.json?product_id=577&brand_id=124&store_id=12422&is_metadata_required=true&anakin=eab8102088f011e894012940773d1c99&device_id=43t5dfs34t34&client_os=eatsure_android'
```

### Sample Response
```json
[PASTE YOUR SAMPLE RESPONSE JSON HERE]

Example:
{
    "product_id": 577,
    "product_name": "Gulkand Kulfi (Pack of 2)",
    "hsn_code": "",
    "product_imageUrl": null,
    "benefits": "Instant Energy",
    "sure_points": 0,
    "product_category_id": 1,
    "small_description": "Gulkand Kulfi (Pack of 2)",
    "big_description": "Gulkand Kulfi (Pack of 2)",
    "is_veg": 1,
    "is_default": null,
    "is_customizable": 0,
    "is_customizable_group": 0,
    "customization_limit": null,
    "spice_level": null,
    "bought_count": null,
    "rating": 4.8,
    "count_of_rating": 8,
    "is_available": 1,
    "is_active": 1,
    "is_back_calculate_tax": 0,
    "tax_category": 184,
    "price": 250,
    "eatsure_exclusive_savings": 0,
    "store_id": 12422,
    "brand_id": 124,
    "client_source_id": 13,
    "offer_price": 0,
    "details": {
        "big_description": null,
        "nutritional": [],
        "tags": [],
        "nutritional_information": [],
        "ingredients": [],
        "preparation_steps": [],
        "facts": "",
        "nutritional_information_header": "Nutritional value",
        "nutritional_information_message": "Value based on default selection, may vary with customisation"
    },
    "feature_tags": [],
    "preparation_time": 0,
    "promo_tags": [
        {
            "name": "Buy 1 Get 1",
            "tag_name": "BUY_1_GET_1",
            "tag_id": 1158,
            "tag_color": "#EEB3FF",
            "tag_priority": 2,
            "tag_for_must_try": false,
            "tag_type": "standard",
            "tag_logo_url": null
        }
    ],
    "ml_tags": [],
    "offer_tags": [
        "BUY_1_GET_1"
    ],
    "is_featured": 0,
    "sequence": 2,
    "display_price": 250,
    "share": null,
    "product_feedback": null,
    "product_code": "PRD178039038",
    "menu_specific_code": "CPR748110324",
    "is_switched_off": 0,
    "switch_off_msg": "",
    "is_variation": 0,
    "is_advance_order": false,
    "is_crosslisted": false,
    "price_without_tax": 250,
    "tax_amount": 0,
    "brand_details": {
        "brand_id": 124,
        "brand_code": "BND195907897",
        "legacy_brand_id": 8,
        "client_source_id": 13,
        "sequence": 0,
        "brand_name": "Behrouz Biryani",
        "inclusive_mrp": 1,
        "is_opened": 1,
        "description": "Description for Behrouz Biryani",
        "background_url": "https://rp-media.dev.faasos.io/catalog/images/7SGQIS9TV4PH.jpeg",
        "logo": "https://rp-media.dev.faasos.io/catalog/images/7SGQIS9TV4PH.jpeg",
        "rectangle_logo": "https://rp-media.dev.faasos.io/catalog/images/7SGQIS9TV4PH.jpeg",
        "banner_image_es": "https://product-assets.faasos.io/eatsure_cms/staging/cfd02d68-473c-4aca-968c-7561d62bf332.jpg",
        "background_url_large": "https://rp-media.dev.faasos.io/catalog/images/7SGQIS9TV4PH.jpeg",
        "main_offering": "behrouz biryani lazeez hyderabadi biryani",
        "delivery_fees": null,
        "start_time": "00:00:00",
        "end_time": "23:59:00",
        "is_exclusive": 0,
        "max_delivery_time": 60,
        "min_delivery_time": 30,
        "parent_store_id": null,
        "slug": "behrouz-biryani",
        "store_slug": "",
        "city_slug": ""
    }
}
```

---

## Instructions for Use

1. **Copy this entire template**
2. **Replace the placeholder text** in the cURL and Sample Response sections with your actual API details
3. **Paste the complete request** to the LLM
4. The LLM will automatically follow the workflow in `.windsurf/workflows/add-api-tests.md` to:
   - Analyze the endpoint
   - Update configuration files
   - Create API class
   - Create test data POJOs
   - Verify responses with curl
   - Create test data JSON with verified scenarios
   - Create data provider
   - Create JSON schema
   - Create assertion class
   - Create test class
   - Run tests and fix any failures

## Quick Copy Format (Minimal Version)

If you prefer a shorter format, use this:

```
Need to automate API tests for below cURL, pasting sample response as well below. Follow guideline set in @[.windsurf/workflows/add-api-tests.md]

curl --location --request [METHOD] '[YOUR_URL_HERE]'

sample response:
{
  [YOUR_JSON_RESPONSE_HERE]
}
```

---

## Notes

- Ensure the cURL command includes all query parameters and headers
- The sample response should be a valid, complete JSON response from a successful API call
- The LLM will automatically verify status codes and error responses using curl before creating test data
- All 20+ test scenarios (mustHave, goodToHave, schema, negative) will be auto-generated and verified
