git # Eatsure API Test Automation - Agentic IDE Guide

## Purpose
This guide enables AI-powered IDEs (like Windsurf, Cursor, GitHub Copilot) to automatically generate complete API test implementations from cURL commands for the Eatsure Platform. Follow this guide sequentially to ensure framework consistency.

---

## Quick Reference: Framework File Locations

```
API Endpoints         → src/test/resources/api.properties
Config Interface      → src/main/java/com/rebelfoods/eatsure/config/ApiConfig.java
Request Entities      → src/main/java/com/rebelfoods/eatsure/entities/{module}/
Request Builders      → src/main/java/com/rebelfoods/eatsure/builders/
API Classes           → src/main/java/com/rebelfoods/eatsure/api/{module}/
Assertion Classes     → src/test/java/com/rebelfoods/eatsure/asserts/{module}/
Test Classes          → src/test/java/com/rebelfoods/eatsure/tests/{module}/
Test Data             → src/test/resources/test-data/{environment}/
```

---

## Input Format: cURL Command

**Expected Input Example:**
```bash
curl --location 'https://eatsure.qa.faasos.io/storefront/get_store_data' \
--header 'Content-Type: application/json' \
--header 'client_os: eatsure_android' \
--data '{
    "lat": "12.9716",
    "long": "77.5946",
    "store_id": "STORE001"
}'
```

---

## Step-by-Step Implementation Process

### STEP 1: Parse cURL Command

Extract the following information:

| Element | Extract From | Example |
|---------|-------------|---------|
| **HTTP Method** | curl method flag | `POST` (from `--location` or `-X POST`) |
| **Base URL** | URL domain | `https://eatsure.qa.faasos.io` |
| **Base Path** | URL path prefix | `/storefront` |
| **Endpoint Path** | URL endpoint | `/get_store_data` |
| **Headers** | `--header` flags | `Content-Type`, `token`, `uid` |
| **Request Body** | `--data` flag | JSON payload |
| **Authentication** | Presence of `token`/`uid` | Required if `token` header exists |
| **Query Params** | URL query string | From `?param=value` |
| **Path Params** | URL path variables | From `/resource/{id}` |

**Action**: Parse the cURL and store extracted data in a structured format.

---

### STEP 2: Determine Module Name

**Rules:**
1. Extract module name from endpoint path
2. Use singular form (e.g., `order` not `orders`)
3. If endpoint has multiple segments, use the primary resource (e.g., `/v2/grn/accept` → module is `grn`)

**Example Mappings:**
- `/storefront/get_store_data` → Module: `storeFront`
- `/storefront/get_menu` → Module: `menu`
- `/order/place_order` → Module: `order`
- `/customer/get_profile` → Module: `customer`

**Action**: Determine `moduleName` = extracted from endpoint

---

### STEP 3: Add Endpoint to `api.properties`

**File**: `src/test/resources/api.properties`

**Rules:**
1. Property name: lowercase with underscores
2. Value: endpoint path only (no base URL)
3. Use path parameter placeholders: `{paramName}`

**Template:**
```properties
{endpoint_name}={endpoint_path}
```

**Example:**
```properties
get_store_data=/get_store_data
get_menu=/get_menu
place_order=/place_order
```

**Action**: 
1. Read existing `api.properties`
2. Check if endpoint already exists
3. If not, append new property at the end
4. Preserve existing content

---

### STEP 4: Update `ApiConfig.java`

**File**: `src/main/java/com/rebelfoods/eatsure/config/ApiConfig.java`

**Rules:**
1. Method name: camelCase version of property name
2. Return type: Always `String`
3. Use `@Key` annotation with property name

**Template:**
```java
@Key("{property_name}")
String {methodName}();
```

**Example:**
```java
@Key("get_store_data")
String getStoreData();

@Key("get_menu")
String getMenu();
```

**Action**:
1. Read existing `ApiConfig.java`
2. Find the closing brace before the last `}`
3. Add new method before the closing brace
4. Maintain alphabetical order if possible

---

### STEP 5: Create Request Entity POJOs

**File**: `src/main/java/com/rebelfoods/eatsure/entities/{module}/{RequestName}.java`

**Rules:**
1. Class name: PascalCase + `Request` suffix (e.g., `CreateOrderRequest`)
2. Always include these annotations:
   - `@Data`
   - `@AllArgsConstructor`
   - `@NoArgsConstructor`
   - `@Builder(setterPrefix = "set")`
   - `@JsonInclude(JsonInclude.Include.NON_NULL)`
3. Field annotations:
   - `@JsonProperty("json_field_name")` - Maps JSON fields
   - `@PodamStringValue(strValue = "default_value")` - For test data generation
   - `@PodamCollection(nbrElements = X)` - For collections
4. Field types:
   - Use wrapper types (`Integer`, `Double`, `Boolean`)
   - Use `String` for dates
   - Create nested objects for complex structures

**Template:**
```java
package com.rebelfoods.eatsure.entities.{module};

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uk.co.jemos.podam.common.PodamStringValue;
import uk.co.jemos.podam.common.PodamCollection;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(setterPrefix = "set")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class {RequestName} {

    @PodamStringValue(strValue = "{default_value}")
    @JsonProperty("{json_field_name}")
    private {Type} {fieldName};

    // Repeat for all fields
}
```

**Example from cURL**:
```java
package com.rebelfoods.eatsure.entities.storeFront;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uk.co.jemos.podam.common.PodamStringValue;
import uk.co.jemos.podam.common.PodamCollection;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(setterPrefix = "set")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetStoreDataRequest {

    @PodamStringValue(strValue = "12.9716")
    @JsonProperty("lat")
    private String latitude;

    @PodamStringValue(strValue = "77.5946")
    @JsonProperty("long")
    private String longitude;

    @PodamStringValue(strValue = "STORE001")
    @JsonProperty("store_id")
    private String storeId;
}
```

**Action**:
1. Create directory if not exists: `src/main/java/com/rebelfoods/eatsure/entities/{module}/`
2. Parse JSON from cURL body
3. Create main request class
4. Create nested classes for complex objects (e.g., `OrderItem`, `DeliveryAddress`)

**Nested Object Example**:
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(setterPrefix = "set")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StoreLocation {

    @PodamStringValue(strValue = "12.9716")
    @JsonProperty("latitude")
    private String latitude;

    @PodamStringValue(strValue = "77.5946")
    @JsonProperty("longitude")
    private String longitude;

    @JsonProperty("city_name")
    private String cityName;
}
```

---

### STEP 6: Create Request Builder

**File**: `src/main/java/com/rebelfoods/eatsure/builders/{Module}RequestBuilder.java`

**Rules:**
1. Class name: `{Module}RequestBuilder` (e.g., `OrderRequestBuilder`)
2. Make class `final` with private constructor
3. Provide static factory methods:
   - `getDefault()` - Returns request with auto-generated data
   - `getWithCustomData(...)` - Returns request with specific data
   - `getWithInvalidData()` - For negative tests
   - `getWithMissingFields()` - For negative tests

**Template:**
```java
package com.rebelfoods.eatsure.builders;

import com.rebelfoods.eatsure.entities.{module}.{RequestName};
import uk.co.jemos.podam.api.PodamFactoryImpl;

public final class {Module}RequestBuilder {

    private {Module}RequestBuilder() {
    }

    public static {RequestName} getDefault() {
        {RequestName} request = new PodamFactoryImpl()
                .manufacturePojo({RequestName}.class);
        
        // Override specific fields if needed
        // request.setFieldName(value);
        
        return request;
    }

    public static {RequestName} getWithCustomData({params}) {
        {RequestName} request = getDefault();
        // Set custom fields
        return request;
    }

    public static {RequestName} getWithInvalidData() {
        {RequestName} request = getDefault();
        // Set invalid data for negative tests
        return request;
    }

    public static {RequestName} getWithMissingFields() {
        return {RequestName}.builder()
                .set{Field1}(null)
                .set{Field2}(null)
                .build();
    }
}
```

**Action**:
1. Create file in `src/main/java/com/rebelfoods/eatsure/builders/`
2. Implement at least `getDefault()` method
3. Add 2-3 custom data methods based on use case

---

### STEP 7: Create API Class

**File**: `src/main/java/com/rebelfoods/eatsure/api/{module}/{Module}API.java`

**Rules:**
1. Class name: `{Module}API` in PascalCase (e.g., `OrderAPI`, `GrnAPI`)
2. Make class `final`
3. Implement builder pattern for authentication:
   - Private constructor accepting `UserType`
   - Static factory method `useAs(UserType userType)`
   - Private field `userType`
4. Method types:
   - **Static methods**: For non-authenticated endpoints
   - **Instance methods**: For authenticated endpoints
5. Always return `Response` object
6. Use `SpecFactory` for request specifications
7. Use `ApiConfigFactory.getConfig()` for endpoints

**Template - Static Method (No Auth)**:
```java
public static Response {methodName}({RequestName} request) {
    return given()
            .spec(SpecFactory.get().build())
            .basePath(ApiConfigFactory.getConfig().v2())
            .body(request)
            .log().ifValidationFails()
            .when()
            .{httpMethod}(ApiConfigFactory.getConfig().{endpointMethod}())
            .then()
            .log().ifError()
            .extract()
            .response();
}
```

**Template - Instance Method (With Auth)**:
```java
public Response {methodName}({params}) {
    return given()
            .spec(SpecFactory.getSpecFor(this.userType).build())
            .basePath(ApiConfigFactory.getConfig().v2())
            .body(request)
            .log().ifValidationFails()
            .when()
            .{httpMethod}(ApiConfigFactory.getConfig().{endpointMethod}())
            .then()
            .log().ifError()
            .extract()
            .response();
}
```

**Complete Example**:
```java
package com.rebelfoods.eatsure.api.storeFront;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.constants.FrameworkConstants.CLIENT_OS;
import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;
import com.rebelfoods.eatsure.entities.storeFront.GetStoreDataRequest;
import io.restassured.response.Response;

public final class GetStoreDataAPI {

    private final UserType userType;

    private OrderAPI(UserType userType) {
        this.userType = userType;
    }

    public static GetStoreDataAPI useAs(CLIENT_OS clientOS) {
        return new GetStoreDataAPI(clientOS);
    }

    // Static method for get store data
    public static Response get(CLIENT_OS clientOS, String latitude, String longitude) {
        return given()
                .spec(SpecFactory.getSpecFor(clientOS).build())
                .basePath(ApiConfigFactory.getConfig().storeFront())
                .queryParam("lat", latitude)
                .queryParam("long", longitude)
                .log().ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getStoreData())
                .then()
                .log().ifError()
                .extract()
                .response();
    }
}
```

**Decision Logic for Authentication**:
```
IF cURL has 'token' or 'uid' headers:
    → Use instance method with SpecFactory.getSpecFor(this.userType)
ELSE:
    → Use static method with SpecFactory.get()
```

**Action**:
1. Create directory if needed: `src/main/java/com/rebelfoods/eatsure/api/{module}/`
2. Create API class file
3. Implement builder pattern
4. Add method corresponding to cURL endpoint
5. Determine if authentication is needed based on headers

---

### STEP 8: Create Custom Assertion Class

**File**: `src/test/java/com/rebelfoods/eatsure/asserts/{module}/Verify{Action}Response.java`

**Rules:**
1. Class name: `Verify{Action}Response` (e.g., `VerifyCreateOrderResponse`)
2. Extend `VerifyResponse<YourClassName>`
3. Private constructor accepting `Response`
4. Static factory method `assertThat(Response response)`
5. Each assertion method:
   - Returns `this` (fluent interface)
   - Uses `@Step` annotation with description
   - Uses `softAssertions.assertThat()`
   - Uses `.describedAs()` for field name

**Template**:
```java
package com.rebelfoods.eatsure.asserts.{module};

import com.rebelfoods.eatsure.asserts.VerifyResponse;
import io.qameta.allure.Step;
import io.restassured.response.Response;

public class Verify{Action}Response extends VerifyResponse<Verify{Action}Response> {

    private Verify{Action}Response(Response response) {
        super(Verify{Action}Response.class, response);
    }

    public static Verify{Action}Response assertThat(Response response) {
        return new Verify{Action}Response(response);
    }

    @Step("{Assertion description}")
    public Verify{Action}Response {assertionMethod}() {
        softAssertions.assertThat(response.jsonPath().getString("field"))
                .describedAs("field_name")
                .isNotNull()
                .isNotEmpty();
        return this;
    }

    @Step("{Field} is {0}")
    public Verify{Action}Response {fieldName}Is({Type} expected) {
        {Type} actual = response.jsonPath().get{Type}("field.path");
        softAssertions.assertThat(actual)
                .describedAs("field_name")
                .isEqualTo(expected);
        return this;
    }

    @Step("Error message contains {0}")
    public Verify{Action}Response errorMessageContains(String errorMsg) {
        String actual = response.jsonPath().getString("error.message");
        softAssertions.assertThat(actual)
                .describedAs("error_message")
                .contains(errorMsg);
        return this;
    }
}
```

**Common Assertion Methods to Include**:
1. `{resource}IsCreated()` - For POST endpoints
2. `{resource}IsUpdated()` - For PUT endpoints
3. `{resource}IsDeleted()` - For DELETE endpoints
4. `{fieldName}Is({Type} expected)` - For specific field validation
5. `errorMessageContains(String msg)` - For negative tests
6. `{fieldName}IsNotNull()` - For existence checks

**Example**:
```java
package com.rebelfoods.eatsure.asserts.storeFront;

import com.rebelfoods.eatsure.asserts.VerifyResponse;
import io.qameta.allure.Step;
import io.restassured.response.Response;

public class VerifyGetStoreDataResponse extends VerifyResponse<VerifyGetStoreDataResponse> {

    private VerifyGetStoreDataResponse(Response response) {
        super(VerifyGetStoreDataResponse.class, response);
    }

    public static VerifyGetStoreDataResponse assertThat(Response response) {
        return new VerifyGetStoreDataResponse(response);
    }

    @Step("Stores array is not null")
    public VerifyGetStoreDataResponse storesArrayIsNotNull() {
        softAssertions.assertThat(response.jsonPath().getList("stores"))
                .describedAs("stores array")
                .isNotNull();
        return this;
    }

    @Step("Store code is {0}")
    public VerifyGetStoreDataResponse hasStoreCode(String expectedStoreCode) {
        String actualStoreCode = response.jsonPath().getString("stores[0].store_code");
        softAssertions.assertThat(actualStoreCode)
                .describedAs("store_code")
                .isEqualTo(expectedStoreCode);
        return this;
    }

    @Step("Store name is {0}")
    public VerifyGetStoreDataResponse hasStoreName(String expectedStoreName) {
        String actualStoreName = response.jsonPath().getString("stores[0].name");
        softAssertions.assertThat(actualStoreName)
                .describedAs("store_name")
                .isEqualTo(expectedStoreName);
        return this;
    }

    @Step("Error message contains {0}")
    public VerifyGetStoreDataResponse errorMessageContains(String errorMessage) {
        String actualError = response.jsonPath().getString("error.message");
        softAssertions.assertThat(actualError)
                .describedAs("error_message")
                .contains(errorMessage);
        return this;
    }
}
```

**Action**:
1. Create directory if needed: `src/test/java/com/rebelfoods/eatsure/asserts/{module}/`
2. Create assertion class
3. Implement at least 3-4 common assertion methods
4. Include error assertion for negative tests

---

### STEP 9: Create Test Data JSON (Optional - For Data-Driven Testing)

**File**: `src/test/resources/test-data/{environment}/{module}-data.json`

**Rules:**
1. Wrap data in an array under a key: `"{module}Data"`
2. Include `scenario` field for description
3. Include `expectedStatus` field
4. Include all request fields

**Template**:
```json
{
    "{module}Data": [
        {
            "scenario": "Valid {Resource}",
            "field1": "value1",
            "field2": "value2",
            "expectedStatus": 200
        },
        {
            "scenario": "Invalid {Field}",
            "field1": "invalid_value",
            "field2": "value2",
            "expectedStatus": 400
        }
    ]
}
```

**Example**:
```json
{
    "orderData": [
        {
            "scenario": "Valid Order",
            "customerId": "CUST001",
            "paymentMethod": "CARD",
            "totalAmount": 200.0,
            "expectedStatus": 200
        },
        {
            "scenario": "Invalid Customer ID",
            "customerId": "",
            "paymentMethod": "CARD",
            "totalAmount": 200.0,
            "expectedStatus": 400
        },
        {
            "scenario": "Invalid Payment Method",
            "customerId": "CUST001",
            "paymentMethod": "INVALID",
            "totalAmount": 200.0,
            "expectedStatus": 400
        }
    ]
}
```

**Wrapper POJO**:
```java
package com.rebelfoods.spark.entities.{module};

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class {Module}DataWrapper {
    private List<{Module}Data> {module}Data;
}
```

**Data POJO**:
```java
package com.rebelfoods.spark.entities.{module};

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class {Module}Data {
    private String scenario;
    private String field1;
    private String field2;
    private Integer expectedStatus;
}
```

**Action**:
1. Create JSON file at `src/test/resources/test-data/qa/{module}-data.json`
2. Include 3-5 test scenarios (mix of positive and negative)
3. Create wrapper and data POJOs

---

### STEP 10: Create Test Class

**File**: `src/test/java/com/rebelfoods/eatsure/tests/{module}/{Module}Tests.java`

**Rules:**
1. Class name: `{Module}Tests` (e.g., `OrderTests`)
2. Add class-level annotations:
   - `@Feature("Module Name")`
   - `@Slf4j`
3. Test method structure:
   - Name: `test{Action}{Scenario}` (e.g., `testCreateOrderWithValidData`)
   - Annotations: `@Test`, `@Severity`
   - Groups: Module-specific + category
4. Must include:
   - At least 1 positive test
   - At least 1 negative test
   - Optional: 1 data-driven test
   - Optional: 1 E2E test

**Template - Positive Test**:
```java
@Test(groups = {"{Module}Regression", "Smoke"}, 
      description = "Verify {action} with valid data")
@Severity(SeverityLevel.CRITICAL)
public void test{Action}WithValidData() {
    log.info("=== Test: {Action} with Valid Data ===");
    
    // Arrange
    {Request} request = {Module}RequestBuilder.getDefault();
    
    // Act
    Response response = {Module}API.{method}(request);
    
    // Assert
    Verify{Action}Response.assertThat(response)
            .statusCodeIs(200)
            .{resource}IsCreated()
            .messageIs("ok")
            .assertAll();
    
    log.info("{Resource} created successfully");
}
```

**Template - Negative Test**:
```java
@Test(groups = {"{Module}Regression", "NegativeTests"}, 
      description = "Verify {action} fails with invalid data")
@Severity(SeverityLevel.NORMAL)
public void test{Action}WithInvalidData() {
    log.info("=== Test: {Action} with Invalid Data (Negative) ===");
    
    // Arrange
    {Request} request = {Module}RequestBuilder.getWithInvalidData();
    
    // Act
    Response response = {Module}API.{method}(request);
    
    // Assert
    Verify{Action}Response.assertThat(response)
            .statusCodeIs(400)
            .errorMessageContains("invalid")
            .assertAll();
    
    log.info("Validation failed as expected");
}
```

**Template - Data-Driven Test**:
```java
@DataProvider(name = "{module}DataProvider")
public Object[][] get{Module}Data() {
    String environment = ConfigFactory.getConfig().environment();
    String filePath = String.format("test-data/%s/{module}-data.json", environment);
    {Module}DataWrapper wrapper = JsonDataReader.readJsonFile(filePath, {Module}DataWrapper.class);
    return wrapper.get{Module}Data().stream()
            .map(data -> new Object[]{data})
            .toArray(Object[][]::new);
}

@Test(dataProvider = "{module}DataProvider", 
      groups = {"{Module}Regression", "DataDriven"},
      description = "Verify {action} with multiple scenarios")
@Severity(SeverityLevel.CRITICAL)
public void test{Action}WithDataProvider({Module}Data data) {
    log.info("=== Test: {} ===", data.getScenario());
    
    // Arrange
    {Request} request = {Module}RequestBuilder.getWithCustomData(data.getField1(), data.getField2());
    
    // Act
    Response response = {Module}API.{method}(request);
    
    // Assert
    Verify{Action}Response.assertThat(response)
            .statusCodeIs(data.getExpectedStatus())
            .assertAll();
    
    log.info("Scenario '{}' completed", data.getScenario());
}
```

**Complete Example**:
```java
package com.rebelfoods.eatsure.tests.storeFront;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.rebelfoods.eatsure.api.storeFront.GetStoreDataAPI;
import com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse;
import com.rebelfoods.eatsure.constants.FrameworkConstants.CLIENT_OS;
import com.rebelfoods.eatsure.builders.StoreRequestBuilder;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.entities.storeFront.GetStoreDataRequest;
import com.rebelfoods.eatsure.entities.storeFront.StoreData;
import com.rebelfoods.eatsure.entities.storeFront.StoreDataWrapper;
import com.rebelfoods.eatsure.utils.JsonDataReader;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Feature("Store Management")
@Slf4j
public class GetStoreDataTests {

    @Test(groups = {"storeFrontRegression", "Smoke"}, 
          description = "Verify get store data with valid coordinates")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetStoreDataWithValidCoordinates() {
        log.info("=== Test: Get Store Data with Valid Coordinates ===");
        
        String latitude = "12.9716";
        String longitude = "77.5946";
        Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, latitude, longitude);
        
        VerifyGetStoreDataResponse.assertThat(response)
                .statusCodeIs(200)
                .storesArrayIsNotNull()
                .messageIs("ok")
                .assertAll();
        
        log.info("Store data retrieved successfully");
    }

    @Test(groups = {"storeFrontRegression", "NegativeTests"}, 
          description = "Verify get store data fails with invalid coordinates")
    @Severity(SeverityLevel.NORMAL)
    public void testGetStoreDataWithInvalidCoordinates() {
        log.info("=== Test: Get Store Data with Invalid Coordinates (Negative) ===");
        
        String latitude = "invalid";
        String longitude = "invalid";
        Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, latitude, longitude);
        
        VerifyGetStoreDataResponse.assertThat(response)
                .statusCodeIs(400)
                .errorMessageContains("Invalid coordinates")
                .assertAll();
        
        log.info("Store data retrieval failed as expected");
    }

    @Test(groups = {"storeFrontRegression", "NegativeTests"}, 
          description = "Verify get store data fails with missing coordinates")
    @Severity(SeverityLevel.NORMAL)
    public void testGetStoreDataWithMissingCoordinates() {
        log.info("=== Test: Get Store Data with Missing Coordinates (Negative) ===");
        
        String latitude = "";
        String longitude = "";
        Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, latitude, longitude);
        
        VerifyGetStoreDataResponse.assertThat(response)
                .statusCodeIs(400)
                .errorMessageContains("required")
                .assertAll();
        
        log.info("Validation failed as expected");
    }

    @DataProvider(name = "storeDataProvider")
    public Object[][] getStoreData() {
        String environment = ConfigFactory.getConfig().environment();
        String filePath = String.format("test-data/%s/store-data.json", environment);
        StoreDataWrapper wrapper = JsonDataReader.readJsonFile(filePath, StoreDataWrapper.class);
        return wrapper.getStoreData().stream()
                .map(data -> new Object[]{data})
                .toArray(Object[][]::new);
    }

    @Test(dataProvider = "storeDataProvider", 
          groups = {"storeFrontRegression", "DataDriven"},
          description = "Verify get store data with multiple scenarios")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetStoreDataWithDataProvider(StoreData data) {
        log.info("=== Test: {} ===", data.getScenario());
        
        Response response = GetStoreDataAPI.get(
                CLIENT_OS.valueOf(data.getClientOS()),
                data.getLatitude(),
                data.getLongitude()
        );
        
        VerifyGetStoreDataResponse.assertThat(response)
                .statusCodeIs(data.getExpectedStatus())
                .assertAll();
        
        log.info("Scenario '{}' completed", data.getScenario());
    }
}
```

**Test Groups to Use**:
- `{Module}Regression` - Module-specific regression
- `Smoke` - Quick smoke tests
- `NegativeTests` - Error handling tests
- `DataDriven` - Data provider tests
- `E2E` - End-to-end workflows

**Severity Levels**:
- `BLOCKER` - Critical functionality, blocks entire system
- `CRITICAL` - Main functionality
- `NORMAL` - Normal features
- `MINOR` - Minor features
- `TRIVIAL` - UI/cosmetic issues

**Action**:
1. Create directory: `src/test/java/com/rebelfoods/eatsure/tests/{module}/`
2. Create test class
3. Implement at least 3 tests: 1 positive, 1 negative, 1 data-driven
4. Use appropriate groups and severity

---

## Complete Implementation Checklist

When given a cURL command, execute these steps in order:

- [ ] **STEP 1**: Parse cURL and extract all components
- [ ] **STEP 2**: Determine module name from endpoint
- [ ] **STEP 3**: Add endpoint to `api.properties`
- [ ] **STEP 4**: Update `ApiConfig.java` with new method
- [ ] **STEP 5**: Create request entity POJO(s) with all annotations
- [ ] **STEP 6**: Create request builder with multiple factory methods
- [ ] **STEP 7**: Create API class with appropriate authentication
- [ ] **STEP 8**: Create custom assertion class with 3-5 methods
- [ ] **STEP 9**: Create test data JSON (optional but recommended)
- [ ] **STEP 10**: Create test class with minimum 3 tests

---

## Example: Complete Flow from cURL to Tests

### Input cURL:
```bash
curl --location 'https://eatsure.qa.faasos.io/storefront/get_store_data' \
--header 'Content-Type: application/json' \
--header 'client_os: eatsure_android' \
--data '{
    "lat": "12.9716",
    "long": "77.5946"
}'
```

### Expected Output Structure:

**1. `api.properties`**:
```properties
create_shipment=/create_shipment
```

**2. `ApiConfig.java`**:
```java
@Key("create_shipment")
String createShipment();
```

**3. `CreateShipmentRequest.java`**:
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(setterPrefix = "set")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateShipmentRequest {
    @PodamStringValue(strValue = "ORD123")
    @JsonProperty("order_id")
    private String orderId;
    
    @PodamStringValue(strValue = "BlueDart")
    @JsonProperty("carrier")
    private String carrier;
    
    @PodamStringValue(strValue = "BD123456")
    @JsonProperty("tracking_number")
    private String trackingNumber;
    
    @PodamStringValue(strValue = "2026-01-20")
    @JsonProperty("estimated_delivery")
    private String estimatedDelivery;
}
```

**4. `ShipmentRequestBuilder.java`**:
```java
public final class ShipmentRequestBuilder {
    private ShipmentRequestBuilder() {}
    
    public static CreateShipmentRequest getDefault() {
        return new PodamFactoryImpl().manufacturePojo(CreateShipmentRequest.class);
    }
    
    public static CreateShipmentRequest getWithInvalidOrderId() {
        CreateShipmentRequest request = getDefault();
        request.setOrderId("");
        return request;
    }
}
```

**5. `ShipmentAPI.java`**:
```java
public final class ShipmentAPI {
    private final UserType userType;
    
    private ShipmentAPI(UserType userType) {
        this.userType = userType;
    }
    
    public static ShipmentAPI useAs(UserType userType) {
        return new ShipmentAPI(userType);
    }
    
    public Response createShipment(CreateShipmentRequest request) {
        return given()
                .spec(SpecFactory.getSpecFor(this.userType).build())
                .basePath(ApiConfigFactory.getConfig().v2())
                .body(request)
                .log().ifValidationFails()
                .when()
                .post(ApiConfigFactory.getConfig().createShipment())
                .then()
                .log().ifError()
                .extract()
                .response();
    }
}
```

**6. `VerifyCreateShipmentResponse.java`**:
```java
public class VerifyCreateShipmentResponse extends VerifyResponse<VerifyCreateShipmentResponse> {
    private VerifyCreateShipmentResponse(Response response) {
        super(VerifyCreateShipmentResponse.class, response);
    }
    
    public static VerifyCreateShipmentResponse assertThat(Response response) {
        return new VerifyCreateShipmentResponse(response);
    }
    
    @Step("Shipment is created")
    public VerifyCreateShipmentResponse shipmentIsCreated() {
        softAssertions.assertThat(response.jsonPath().getString("data.shipment_id"))
                .describedAs("shipment_id").isNotNull();
        return this;
    }
}
```

**7. `ShipmentTests.java`**:
```java
@Feature("Shipment Management")
@Slf4j
public class ShipmentTests {
    
    @Test(groups = {"ShipmentRegression", "Smoke"})
    @Severity(SeverityLevel.CRITICAL)
    public void testCreateShipmentWithValidData() {
        CreateShipmentRequest request = ShipmentRequestBuilder.getDefault();
        Response response = ShipmentAPI.useAs(UserType.STOREMANAGER).createShipment(request);
        
        VerifyCreateShipmentResponse.assertThat(response)
                .statusCodeIs(200)
                .shipmentIsCreated()
                .assertAll();
    }
    
    @Test(groups = {"ShipmentRegression", "NegativeTests"})
    @Severity(SeverityLevel.NORMAL)
    public void testCreateShipmentWithInvalidOrderId() {
        CreateShipmentRequest request = ShipmentRequestBuilder.getWithInvalidOrderId();
        Response response = ShipmentAPI.useAs(UserType.STOREMANAGER).createShipment(request);
        
        VerifyCreateShipmentResponse.assertThat(response)
                .statusCodeIs(400)
                .assertAll();
    }
}
```

---

## Special Cases Handling

### Case 1: Path Parameters in URL
**cURL**: `curl 'https://spark.qa.faasos.io/v2/order/ORD123'`

**api.properties**:
```properties
get_order=/order/{id}
```

**API Method**:
```java
public Response getOrder(String orderId) {
    return given()
            .spec(SpecFactory.getSpecFor(this.userType).build())
            .basePath(ApiConfigFactory.getConfig().v2())
            .pathParam("id", orderId)  // Add this
            .when()
            .get(ApiConfigFactory.getConfig().getOrder())
            // ...
}
```

### Case 2: Query Parameters
**cURL**: `curl 'https://spark.qa.faasos.io/v2/orders?page=1&limit=10'`

**API Method**:
```java
public Response listOrders(int page, int limit) {
    return given()
            .spec(SpecFactory.getSpecFor(this.userType).build())
            .basePath(ApiConfigFactory.getConfig().v2())
            .queryParam("page", page)
            .queryParam("limit", limit)
            .when()
            .get(ApiConfigFactory.getConfig().listOrders())
            // ...
}
```

### Case 3: File Upload (Multipart)
**cURL**:
```bash
curl --location 'https://spark.qa.faasos.io/v2/upload_document' \
--header 'token: xyz' \
--form 'file=@"/path/to/file.pdf"' \
--form 'tag_name="invoice"'
```

**API Method**:
```java
public Response uploadDocument(String filePath, String tagName) {
    File file = new File(filePath);
    return given()
            .spec(SpecFactory.getSpecFor(this.userType).build())
            .basePath(ApiConfigFactory.getConfig().v2())
            .contentType("multipart/form-data")
            .multiPart("file", file, "application/pdf")
            .multiPart("tag_name", tagName)
            .when()
            .post(ApiConfigFactory.getConfig().uploadDocument())
            // ...
}
```

### Case 4: Custom Headers
**cURL**:
```bash
curl 'https://spark.qa.faasos.io/v2/orders' \
--header 'token: xyz' \
--header 'country_code: IND' \
--header 'referer: https://spark.qa.faasos.io/orders'
```

**API Method**:
```java
public Response getOrders(String countryCode, String referer) {
    return given()
            .spec(SpecFactory.getSpecFor(this.userType).build())
            .basePath(ApiConfigFactory.getConfig().v2())
            .header("country_code", countryCode)
            .header("referer", referer)
            .when()
            .get(ApiConfigFactory.getConfig().getOrders())
            // ...
}
```

### Case 5: Different HTTP Methods

**GET**: `.when().get(endpoint)`
**POST**: `.when().post(endpoint)`
**PUT**: `.when().put(endpoint)`
**DELETE**: `.when().delete(endpoint)`
**PATCH**: `.when().patch(endpoint)`

---

## Naming Conventions Summary

| Element | Convention | Example |
|---------|-----------|---------|
| Module Name | lowercase singular | `order`, `grn`, `shipment` |
| Property Key | lowercase_underscore | `create_order`, `get_order_details` |
| Config Method | camelCase | `createOrder()`, `getOrderDetails()` |
| Request Class | PascalCase + Request | `CreateOrderRequest` |
| Builder Class | PascalCase + RequestBuilder | `OrderRequestBuilder` |
| API Class | PascalCase + API | `OrderAPI` |
| Assertion Class | Verify + PascalCase + Response | `VerifyCreateOrderResponse` |
| Test Class | PascalCase + Tests | `OrderTests` |
| Test Method | test + Action + Scenario | `testCreateOrderWithValidData` |
| JSON Field | lowercase_underscore | `customer_id`, `order_items` |
| Java Field | camelCase | `customerId`, `orderItems` |

---

## Validation Checklist

Before completing implementation, verify:

- [ ] All imports are present and correct
- [ ] Package names follow convention: `com.rebelfoods.spark.{layer}.{module}`
- [ ] Lombok annotations are present on POJOs
- [ ] Builder pattern uses `setterPrefix = "set"`
- [ ] JSON field names match cURL payload
- [ ] API methods return `Response` type
- [ ] Authentication logic is correct (static vs instance)
- [ ] Test classes have `@Feature` and `@Slf4j`
- [ ] Test methods have `@Test`, groups, description, and `@Severity`
- [ ] Assertions call `.assertAll()` at the end
- [ ] Logging statements are present in tests
- [ ] At least 1 positive and 1 negative test exists

---

## Common Errors to Avoid

1. **Missing `.assertAll()`**: Always call at the end of assertion chain
2. **Wrong authentication type**: Check cURL headers for token/uid
3. **Hardcoded values**: Use config files and builders
4. **Missing package statement**: Always include correct package
5. **Wrong import statements**: Ensure all imports are correct
6. **Not using builder pattern**: Always use `Builder.getDefault()`
7. **Missing Lombok annotations**: Required for all POJOs
8. **Wrong test groups**: Use module-specific groups
9. **No logging**: Add log statements in tests
10. **Incomplete assertions**: Validate all critical fields

---

## Final Notes for Agentic IDEs

1. **Always follow the sequence**: Steps 1-10 in order
2. **Never skip annotations**: They are critical for framework functionality
3. **Maintain consistency**: Follow existing patterns in codebase
4. **Generate complete files**: Don't leave placeholders or TODOs
5. **Validate JSON syntax**: Ensure valid JSON in test data files
6. **Check existing code**: Avoid duplicating existing endpoints/tests
7. **Use appropriate imports**: Import only what's needed
8. **Follow Java conventions**: Proper indentation, bracing, naming
9. **Test immediately**: After generation, tests should be runnable
10. **Document edge cases**: Add comments for complex logic only

---

## Quick Command Reference

```bash
# Run generated tests
mvn clean test -Dtest={Module}Tests

# Run specific test method
mvn clean test -Dtest={Module}Tests#test{Method}

# Generate Allure report
mvn clean test && mvn allure:serve

# Run with specific environment
mvn clean test -Denvironment=staging

# Run with groups
mvn clean test -Dgroups={Module}Regression
```

---

**This guide ensures consistent, high-quality API test generation from cURL commands. Follow each step precisely for best results.**
