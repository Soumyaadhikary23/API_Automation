# Eatsure API Test Automation Framework - Developer Guide

## Table of Contents
1. [Framework Overview](#framework-overview)
2. [Architecture & Design Patterns](#architecture--design-patterns)
3. [Prerequisites & Setup](#prerequisites--setup)
4. [Framework Structure](#framework-structure)
5. [Adding New API Tests - Step by Step](#adding-new-api-tests---step-by-step)
6. [Configuration Management](#configuration-management)
7. [Writing Test Cases](#writing-test-cases)
8. [Assertions & Validations](#assertions--validations)
9. [Data-Driven Testing](#data-driven-testing)
10. [Test Groups & Organization](#test-groups--organization)
11. [Running Tests](#running-tests)
12. [Reporting](#reporting)
13. [Best Practices](#best-practices)

---

## Framework Overview

This is a **RestAssured-based API Test Automation Framework** for **Eatsure Platform** built with **Java 17**, **TestNG**, and **Maven**. It follows industry best practices including:
- **Page Object Model** adaptation for APIs (API Object Model)
- **Builder Pattern** for request construction
- **Fluent Assertions** using AssertJ
- **Data-Driven Testing** with TestNG DataProvider and JSON files
- **Configuration Management** using Owner library
- **Allure Reporting** for detailed test reports
- **Lombok** for reducing boilerplate code

**Key Technologies:**
- Java 17
- Maven 3.x
- RestAssured 5.5.0
- TestNG 7.10.2
- Allure 2.29.1
- Lombok 1.18.36
- Owner 1.0.12 (Configuration Management)
- AssertJ 3.26.3 (Fluent Assertions)
- Podam 8.0.0 (Test Data Generation)

---

## Architecture & Design Patterns

### 1. API Object Model
Each API module has its own class (e.g., `GetStoreDataAPI.java`, `MenuAPI.java`) containing all related endpoints.

### 2. Builder Pattern
- **For Authentication**: `StoreAPI.useAs(UserType.STOREMANAGER)`
- **For Request Bodies**: `StoreRequestBuilder.getDefault()`

### 3. Fluent Assertions
Custom assertion classes extend `VerifyResponse` to provide chainable validations.

### 4. Configuration Management
Uses **Owner library** to load properties from files and system properties.

### 5. Separation of Concerns
- **`src/main/java`**: Framework core (APIs, builders, entities, config, utils)
- **`src/test/java`**: Test classes, assertions, utilities
- **`src/test/resources`**: Configuration files, test data

---

## Prerequisites & Setup

### 1. Development Environment
- **JDK 17** or higher installed
- **Maven 3.6+** installed
- **IDE**: IntelliJ IDEA or Eclipse (with Lombok plugin)
- **Git** for version control

### 2. Lombok Setup
Install Lombok plugin in your IDE:
- **IntelliJ IDEA**: File → Settings → Plugins → Search "Lombok" → Install
- **Eclipse**: Download `lombok.jar` and run it to install

### 3. Allure Setup (Optional for local reporting)
```bash
# macOS
brew install allure

# Windows (using Scoop)
scoop install allure

# Linux
wget https://github.com/allure-framework/allure2/releases/download/2.29.1/allure-2.29.1.tgz
tar -zxvf allure-2.29.1.tgz
```

### 4. Clone and Build
```bash
git clone git@bitbucket.org:faasos/eatsure-api-qa-automation.git
cd eatsure-api-qa-automation
mvn clean install -DskipTests
```

---

## Framework Structure

```
eatsure-api-qa-automation/
├── src/
│   ├── main/java/com/rebelfoods/eatsure/
│   │   ├── api/                          # API classes (one per module)
│   │   │   ├── storeFront/
│   │   │   │   └── GetStoreDataAPI.java  # Store module APIs
│   │   │   └── menu/
│   │   │       └── MenuAPI.java          # Menu APIs
│   │   ├── auth/                         # Authentication utilities
│   │   │   ├── UserType.java             # Enum for user roles
│   │   │   └── EatsureUserTokenFactory.java
│   │   ├── baseSpec/
│   │   │   └── SpecFactory.java          # RestAssured request/response specs
│   │   ├── builders/                     # Request builders
│   │   │   └── StoreRequestBuilder.java
│   │   ├── config/                       # Configuration interfaces
│   │   │   ├── ApiConfig.java            # API endpoints config
│   │   │   ├── FrameworkConfig.java      # Framework config
│   │   │   ├── StagingConfig.java        # Environment config
│   │   │   └── factory/
│   │   │       ├── ApiConfigFactory.java
│   │   │       ├── ConfigFactory.java
│   │   │       └── StagingConfigFactory.java
│   │   ├── entities/                     # Request/Response POJOs
│   │   │   ├── storeFront/
│   │   │   │   └── StoreData.java
│   │   │   └── menu/
│   │   │       └── MenuRequest.java
│   │   ├── exceptions/                   # Custom exceptions
│   │   └── utils/                        # Utility classes
│   │       ├── RequestUtils.java
│   │       ├── ResponseUtils.java
│   │       └── FakerUtils.java
│   │
│   └── test/
│       ├── java/com/rebelfoods/eatsure/
│       │   ├── asserts/                  # Custom assertion classes
│       │   │   ├── VerifyResponse.java   # Base assertion class
│       │   │   └── storeFront/
│       │   │       └── VerifyGetStoreDataResponse.java
│       │   ├── tests/                    # Test classes
│       │   │   └── storeFront/
│       │   │       └── GetStoreDataTests.java
│       │   ├── listeners/
│       │   │   └── TestMethodListener.java
│       │   └── utils/
│       │       └── JsonDataReader.java
│       │
│       └── resources/
│           ├── config.properties         # Common configuration
│           ├── api.properties            # API endpoints
│           └── test-data/                # Test data files
│               └── qa/
│                   └── store-data.json
│
├── pom.xml
└── README.md
```

---

## Adding New API Tests - Step by Step

### Example: Adding a "Menu" API Test

Let's walk through adding a complete API test module from scratch.

---

### **STEP 1: Add API Endpoints to `api.properties`**

**File**: `src/test/resources/api.properties`

```properties
# Menu API endpoints
get_menu=/get_menu
get_menu_items=/menu_items/{store_id}
update_menu=/update_menu
get_categories=/categories
```

**Rules:**
- Use lowercase with underscores
- Use path parameters in curly braces `{id}`
- No leading base URL (only paths)

---

### **STEP 2: Add Configuration Keys to `ApiConfig.java`**

**File**: `src/main/java/com/rebelfoods/eatsure/config/ApiConfig.java`

```java
@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "system:env",
        "file:${user.dir}/src/test/resources/api.properties",
})
public interface ApiConfig extends Config {

    // ... existing methods ...

    @Key("get_menu")
    String getMenu();

    @Key("get_menu_items")
    String getMenuItems();

    @Key("update_menu")
    String updateMenu();

    @Key("get_categories")
    String getCategories();
}
```

**Rules:**
- Method names should be camelCase
- Use `@Key("property_name")` annotation
- Return type is always `String`

---

### **STEP 3: Create Request/Response Entity POJOs**

**File**: `src/main/java/com/rebelfoods/eatsure/entities/menu/GetMenuRequest.java`

```java
package com.rebelfoods.eatsure.entities.menu;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uk.co.jemos.podam.common.PodamStringValue;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(setterPrefix = "set")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetMenuRequest {

    @PodamStringValue(strValue = "STORE001")
    @JsonProperty("store_id")
    private String storeId;

    @PodamStringValue(strValue = "MENU")
    @JsonProperty("menu_type")
    private String menuType;

    @JsonProperty("include_items")
    private Boolean includeItems;
}
```

**Rules:**
- Use Lombok annotations: `@Data`, `@AllArgsConstructor`, `@NoArgsConstructor`, `@Builder`
- Use `@JsonProperty` for JSON field mapping
- Use `@JsonInclude(JsonInclude.Include.NON_NULL)` to exclude null fields
- Use `@PodamStringValue` for default test data values
- Use builder pattern: `@Builder(setterPrefix = "set")`

---

### **STEP 4: Create Request Builder**

**File**: `src/main/java/com/rebelfoods/eatsure/builders/MenuRequestBuilder.java`

```java
package com.rebelfoods.eatsure.builders;

import com.rebelfoods.eatsure.entities.menu.GetMenuRequest;
import com.rebelfoods.eatsure.utils.FakerUtils;
import uk.co.jemos.podam.api.PodamFactoryImpl;

public final class MenuRequestBuilder {

    private MenuRequestBuilder() {
    }

    public static GetMenuRequest getDefault() {
        GetMenuRequest request = new PodamFactoryImpl()
                .manufacturePojo(GetMenuRequest.class);
        
        request.setStoreId(FakerUtils.getRandomAlphanumeric(10));
        request.setIncludeItems(true);
        
        return request;
    }

    public static GetMenuRequest getWithCustomData(String storeId, String menuType) {
        GetMenuRequest request = getDefault();
        request.setStoreId(storeId);
        request.setMenuType(menuType);
        return request;
    }

    // Add negative test data builders
    public static GetMenuRequest getWithInvalidStoreId() {
        GetMenuRequest request = getDefault();
        request.setStoreId("");
        return request;
    }

    public static GetMenuRequest getWithMissingFields() {
        return GetMenuRequest.builder()
                .setStoreId(null)
                .setMenuType(null)
                .build();
    }
}
```

**Rules:**
- Make class `final` with private constructor (utility class)
- Use Podam to auto-generate default values
- Provide multiple builder methods for different scenarios
- Include negative test data builders

---

### **STEP 5: Create API Class**

**File**: `src/main/java/com/rebelfoods/eatsure/api/menu/MenuAPI.java`

```java
package com.rebelfoods.eatsure.api.menu;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.auth.UserType;
import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;
import com.rebelfoods.eatsure.entities.menu.GetMenuRequest;
import io.restassured.response.Response;

public final class MenuAPI {

    private final UserType userType;

    private MenuAPI(UserType userType) {
        this.userType = userType;
    }

    public static MenuAPI useAs(UserType userType) {
        return new MenuAPI(userType);
    }

    // Non-authenticated endpoint (static)
    public static Response getMenu(GetMenuRequest request) {
        return given()
                .spec(SpecFactory.get().build())
                .basePath(ApiConfigFactory.getConfig().storeFront())
                .body(request)
                .log().ifValidationFails()
                .when()
                .post(ApiConfigFactory.getConfig().getMenu())
                .then()
                .log().ifError()
                .extract()
                .response();
    }

    // Authenticated endpoint (instance)
    public Response getMenuItems(String storeId) {
        return given()
                .spec(SpecFactory.getSpecFor(this.userType).build())
                .basePath(ApiConfigFactory.getConfig().storeFront())
                .pathParam("store_id", storeId)
                .log().ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getMenuItems())
                .then()
                .log().ifError()
                .extract()
                .response();
    }

    // With query parameters
    public Response getCategories(String storeId, String menuType) {
        return given()
                .spec(SpecFactory.getSpecFor(this.userType).build())
                .basePath(ApiConfigFactory.getConfig().storeFront())
                .queryParam("store_id", storeId)
                .queryParam("menu_type", menuType)
                .log().ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getCategories())

    public Response deleteProduct(String productId) {
        return given()
                .spec(SpecFactory.getSpecFor(this.userType).build())
                .basePath(ApiConfigFactory.getConfig().v2())
                .pathParam("id", productId)
                .log().ifValidationFails()
                .when()
                .delete(ApiConfigFactory.getConfig().deleteProduct())
                .then()
                .log().ifError()
                .extract()
                .response();
    }

    public Response listProducts(int page, int limit) {
        return given()
                .spec(SpecFactory.getSpecFor(this.userType).build())
                .basePath(ApiConfigFactory.getConfig().v2())
                .queryParam("page", page)
                .queryParam("limit", limit)
                .log().ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().listProducts())
                .then()
                .log().ifError()
                .extract()
                .response();
    }
}
```

**Rules:**
- Make class `final`
- Use builder pattern: `ProductAPI.useAs(UserType.STOREMANAGER)`
- Static methods for non-authenticated endpoints
- Instance methods for authenticated endpoints
- Always use `SpecFactory` for request specifications
- Use `ApiConfigFactory.getConfig()` to fetch endpoints
- Use `.log().ifValidationFails()` for request logging
- Use `.log().ifError()` for response logging
- Extract response using `.extract().response()`

---

### **STEP 6: Create Custom Assertion Classes**

**File**: `src/test/java/com/rebelfoods/eatsure/asserts/menu/VerifyGetMenuResponse.java`

```java
package com.rebelfoods.eatsure.asserts.menu;

import com.rebelfoods.eatsure.asserts.VerifyResponse;
import io.qameta.allure.Step;
import io.restassured.response.Response;

public class VerifyGetMenuResponse extends VerifyResponse<VerifyGetMenuResponse> {

    private VerifyGetMenuResponse(Response response) {
        super(VerifyGetMenuResponse.class, response);
    }

    public static VerifyGetMenuResponse assertThat(Response response) {
        return new VerifyGetMenuResponse(response);
    }

    @Step("Menu is retrieved successfully")
    public VerifyGetMenuResponse menuIsRetrieved() {
        softAssertions.assertThat(response.jsonPath().getString("data.menu_id"))
                .describedAs("menu_id")
                .isNotNull()
                .isNotEmpty();
        softAssertions.assertThat(response.jsonPath().getString("status"))
                .describedAs("status")
                .isEqualTo("success");
        return this;
    }

    @Step("Store ID is {0}")
    public VerifyGetMenuResponse storeIdIs(String expectedStoreId) {
        String actualStoreId = response.jsonPath().getString("data.store_id");
        softAssertions.assertThat(actualStoreId)
                .describedAs("store_id")
                .isEqualTo(expectedStoreId);
        return this;
    }

    @Step("Menu has {0} categories")
    public VerifyGetMenuResponse hasCategoriesCount(Integer expectedCount) {
        Integer actualCount = response.jsonPath().getInt("data.categories.size()");
        softAssertions.assertThat(actualCount)
                .describedAs("categories_count")
                .isEqualTo(expectedCount);
        return this;
    }

    @Step("Error message contains {0}")
    public VerifyGetMenuResponse errorMessageContains(String errorMessage) {
        String actualError = response.jsonPath().getString("error.message");
        softAssertions.assertThat(actualError)
                .describedAs("error_message")
                .contains(errorMessage);
        return this;
    }
}
```

**Rules:**
- Extend `VerifyResponse<YourClassName>`
- Private constructor accepting `Response`
- Static factory method `assertThat(Response response)`
- Use `@Step` annotation for Allure reporting
- Chain methods returning `this` (fluent interface)
- Use `softAssertions` for multiple validations
- Use `.describedAs()` for better error messages
- Always call `.assertAll()` at the end in tests

---

### **STEP 7: Create Test Data JSON (for Data-Driven Testing)**

**File**: `src/test/resources/test-data/qa/menu-data.json`

```json
{
    "menuData": [
        {
            "scenario": "Valid Menu Request",
            "storeId": "STORE001",
            "menuType": "REGULAR",
            "includeItems": true,
            "expectedStatus": 200
        },
        {
            "scenario": "Menu Without Items",
            "storeId": "STORE002",
            "menuType": "REGULAR",
            "includeItems": false,
            "expectedStatus": 200
        },
        {
            "scenario": "Invalid Store ID",
            "storeId": "",
            "menuType": "REGULAR",
            "includeItems": true,
            "expectedStatus": 400
        }
    ]
}
```

**File**: `src/main/java/com/rebelfoods/eatsure/entities/menu/MenuData.java`

```java
package com.rebelfoods.eatsure.entities.menu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MenuData {
    private String scenario;
    private String storeId;
    private String menuType;
    private Boolean includeItems;
    private Integer expectedStatus;
}
```

**File**: `src/main/java/com/rebelfoods/eatsure/entities/menu/MenuDataWrapper.java`

```java
package com.rebelfoods.eatsure.entities.menu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MenuDataWrapper {
    private List<MenuData> menuData;
}
```

---

### **STEP 8: Write Test Cases**

**File**: `src/test/java/com/rebelfoods/eatsure/tests/menu/MenuTests.java`

```java
package com.rebelfoods.eatsure.tests.menu;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.rebelfoods.eatsure.api.menu.MenuAPI;
import com.rebelfoods.eatsure.asserts.menu.VerifyGetMenuResponse;
import com.rebelfoods.eatsure.auth.UserType;
import com.rebelfoods.eatsure.builders.MenuRequestBuilder;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.entities.menu.GetMenuRequest;
import com.rebelfoods.eatsure.entities.menu.MenuData;
import com.rebelfoods.eatsure.entities.menu.MenuDataWrapper;
import com.rebelfoods.eatsure.utils.JsonDataReader;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Feature("Menu Management")
@Slf4j
public class MenuTests {

    // ==================== POSITIVE TEST CASES ====================

    @Test(groups = {"MenuRegression", "Smoke"}, 
          description = "Verify menu can be retrieved with valid data")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetMenuWithValidData() {
        log.info("=== Test: Get Menu with Valid Data ===");

        GetMenuRequest request = MenuRequestBuilder.getDefault();
        Response response = MenuAPI.getMenu(request);

        VerifyGetMenuResponse.assertThat(response)
                .statusCodeIs(200)
                .menuIsRetrieved()
                .messageIs("ok")
                .assertAll();

        log.info("Menu retrieved successfully");
    }

    @Test(groups = {"ProductRegression"}, 
          description = "Verify product can be retrieved by ID")
    @Severity(SeverityLevel.NORMAL)
    public void testGetProductById() {
        log.info("=== Test: Get Product By ID ===");

        // First create a product
        CreateProductRequest createRequest = ProductRequestBuilder.getDefault();
        Response createResponse = ProductAPI.createProduct(createRequest);
        String productId = createResponse.jsonPath().getString("data.product_id");

        // Then retrieve it
        Response getResponse = ProductAPI.useAs(UserType.STOREMANAGER)
                .getProduct(productId);

        VerifyCreateProductResponse.assertThat(getResponse)
                .statusCodeIs(200)
                .productNameIs(createRequest.getProductName())
                .assertAll();

        log.info("Product retrieved successfully: {}", productId);
    }

    // ==================== NEGATIVE TEST CASES ====================

    @Test(groups = {"ProductRegression", "NegativeTests"}, 
          description = "Verify product creation fails with invalid price")
    @Severity(SeverityLevel.NORMAL)
    public void testCreateProductWithInvalidPrice() {
        log.info("=== Test: Create Product with Invalid Price (Negative) ===");

        CreateProductRequest request = ProductRequestBuilder.getWithInvalidPrice();
        Response response = ProductAPI.createProduct(request);

        VerifyCreateProductResponse.assertThat(response)
                .statusCodeIs(400)
                .errorMessageContains("Invalid price")
                .assertAll();

        log.info("Product creation failed as expected with invalid price");
    }

    @Test(groups = {"ProductRegression", "NegativeTests"}, 
          description = "Verify product creation fails with missing required fields")
    @Severity(SeverityLevel.NORMAL)
    public void testCreateProductWithMissingFields() {
        log.info("=== Test: Create Product with Missing Fields (Negative) ===");

        CreateProductRequest request = ProductRequestBuilder.getWithMissingFields();
        Response response = ProductAPI.createProduct(request);

        VerifyCreateProductResponse.assertThat(response)
                .statusCodeIs(400)
                .errorMessageContains("required")
                .assertAll();

        log.info("Product creation failed as expected with missing fields");
    }

    @Test(groups = {"ProductRegression", "NegativeTests"}, 
          description = "Verify 404 when getting non-existent product")
    @Severity(SeverityLevel.NORMAL)
    public void testGetNonExistentProduct() {
        log.info("=== Test: Get Non-Existent Product (Negative) ===");

        Response response = ProductAPI.useAs(UserType.STOREMANAGER)
                .getProduct("INVALID-ID-999");

        VerifyCreateProductResponse.assertThat(response)
                .statusCodeIs(404)
                .errorMessageContains("not found")
                .assertAll();

        log.info("Product not found as expected");
    }

    // ==================== DATA-DRIVEN TEST ====================

    @DataProvider(name = "productDataProvider")
    public Object[][] getProductData() {
        String environment = ConfigFactory.getConfig().environment();
        String filePath = String.format("test-data/%s/product-data.json", environment);
        ProductDataWrapper wrapper = JsonDataReader.readJsonFile(filePath, ProductDataWrapper.class);
        return wrapper.getProductData().stream()
                .map(data -> new Object[]{data})
                .toArray(Object[][]::new);
    }

    @Test(dataProvider = "productDataProvider", 
          groups = {"ProductRegression", "DataDriven"},
          description = "Verify product creation with multiple data sets")
    @Severity(SeverityLevel.CRITICAL)
    public void testCreateProductWithDataProvider(ProductData data) {
        log.info("=== Test: Data-Driven - {} ===", data.getScenario());

        CreateProductRequest request = CreateProductRequest.builder()
                .setProductName(data.getProductName())
                .setProductCode(data.getProductCode())
                .setCategory(data.getCategory())
                .setPrice(data.getPrice())
                .setQuantity(data.getQuantity())
                .build();

        Response response = ProductAPI.createProduct(request);

        VerifyCreateProductResponse.assertThat(response)
                .statusCodeIs(data.getExpectedStatus())
                .assertAll();

        log.info("Scenario '{}' completed with status {}", 
                data.getScenario(), response.getStatusCode());
    }

    // ==================== E2E TEST ====================

    @Test(groups = {"ProductRegression", "E2E"}, 
          description = "End-to-end product lifecycle test")
    @Severity(SeverityLevel.BLOCKER)
    public void testProductE2ELifecycle() {
        log.info("=== Test: Product E2E Lifecycle ===");

        // Step 1: Create Product
        log.info("Step 1: Creating product");
        CreateProductRequest createRequest = ProductRequestBuilder.getDefault();
        Response createResponse = ProductAPI.createProduct(createRequest);
        VerifyCreateProductResponse.assertThat(createResponse)
                .statusCodeIs(200)
                .productIsCreated()
                .assertAll();
        String productId = createResponse.jsonPath().getString("data.product_id");
        log.info("Product created with ID: {}", productId);

        // Step 2: Get Product
        log.info("Step 2: Retrieving product");
        Response getResponse = ProductAPI.useAs(UserType.STOREMANAGER)
                .getProduct(productId);
        VerifyCreateProductResponse.assertThat(getResponse)
                .statusCodeIs(200)
                .assertAll();
        log.info("Product retrieved successfully");

        // Step 3: Update Product
        log.info("Step 3: Updating product");
        CreateProductRequest updateRequest = ProductRequestBuilder
                .getWithCustomData("Updated Product", "Updated Category");
        Response updateResponse = ProductAPI.useAs(UserType.STOREMANAGER)
                .updateProduct(productId, updateRequest);
        VerifyCreateProductResponse.assertThat(updateResponse)
                .statusCodeIs(200)
                .assertAll();
        log.info("Product updated successfully");

        // Step 4: Verify Update
        log.info("Step 4: Verifying update");
        Response verifyResponse = ProductAPI.useAs(UserType.STOREMANAGER)
                .getProduct(productId);
        VerifyCreateProductResponse.assertThat(verifyResponse)
                .statusCodeIs(200)
                .productNameIs("Updated Product")
                .assertAll();
        log.info("Update verified successfully");

        // Step 5: Delete Product
        log.info("Step 5: Deleting product");
        Response deleteResponse = ProductAPI.useAs(UserType.STOREMANAGER)
                .deleteProduct(productId);
        VerifyCreateProductResponse.assertThat(deleteResponse)
                .statusCodeIs(200)
                .assertAll();
        log.info("Product deleted successfully");

        // Step 6: Verify Deletion
        log.info("Step 6: Verifying deletion");
        Response verifyDeleteResponse = ProductAPI.useAs(UserType.STOREMANAGER)
                .getProduct(productId);
        VerifyCreateProductResponse.assertThat(verifyDeleteResponse)
                .statusCodeIs(404)
                .assertAll();
        log.info("Deletion verified successfully");

        log.info("=== E2E Test Completed Successfully ===");
    }
}
```

---

## Configuration Management

### Overview
The framework uses **Owner library** to manage configurations from multiple sources:
1. System properties (`-Denvironment=qa`)
2. Environment variables
3. Property files

### Configuration Files

#### 1. `config.properties` - Common Framework Configuration
```properties
environment=qa
enableAPILogs=false
```

#### 2. `api.properties` - API Endpoints
```properties
login=/login
v2=/v2
create_grn_request=/create_grn_request
get_grn_details=/get_grn_details
```

### Reading Configuration

```java
// Read framework config
String environment = ConfigFactory.getConfig().environment();
boolean logsEnabled = ConfigFactory.getConfig().enableAPILogs();

// Read API config
String endpoint = ApiConfigFactory.getConfig().createGrnRequest();
```

### Override Configuration at Runtime
```bash
# Override environment
mvn clean test -Denvironment=staging

# Override API logs
mvn clean test -DenableAPILogs=true

# Multiple overrides
mvn clean test -Denvironment=prod -DenableAPILogs=true
```

---

## Writing Test Cases

### Test Structure

```java
@Test(groups = {"GroupName", "Category"}, 
      description = "Test description for reporting")
@Severity(SeverityLevel.CRITICAL)  // BLOCKER, CRITICAL, NORMAL, MINOR, TRIVIAL
public void testMethodName() {
    // Arrange
    CreateProductRequest request = ProductRequestBuilder.getDefault();
    
    // Act
    Response response = ProductAPI.createProduct(request);
    
    // Assert
    VerifyCreateProductResponse.assertThat(response)
            .statusCodeIs(200)
            .productIsCreated()
            .assertAll();  // Always call assertAll() at the end
}
```

### Test Categories

1. **Positive Tests**: Verify expected behavior with valid inputs
2. **Negative Tests**: Verify error handling with invalid inputs
3. **Boundary Tests**: Test edge cases and limits
4. **E2E Tests**: Complete workflow tests
5. **Data-Driven Tests**: Multiple scenarios using DataProvider

---

## Assertions & Validations

### Writing Custom Assertions

All assertion classes extend `VerifyResponse<T>`:

```java
public class VerifyCreateProductResponse extends VerifyResponse<VerifyCreateProductResponse> {
    
    private VerifyCreateProductResponse(Response response) {
        super(VerifyCreateProductResponse.class, response);
    }
    
    public static VerifyCreateProductResponse assertThat(Response response) {
        return new VerifyCreateProductResponse(response);
    }
    
    @Step("Product is created")
    public VerifyCreateProductResponse productIsCreated() {
        softAssertions.assertThat(response.jsonPath().getString("data.product_id"))
                .describedAs("product_id")
                .isNotNull();
        return this;
    }
}
```

### Base Assertion Methods (Available in all custom assertions)

- `statusCodeIs(int code)` - Verify HTTP status code
- `containsValue(String value)` - Check if response body contains value
- `matchesSchema(String schemaPath)` - JSON schema validation
- `messageIs(String message)` - Verify message field
- `statusIs(String status)` - Verify status field

### Usage in Tests

```java
VerifyCreateProductResponse.assertThat(response)
        .statusCodeIs(200)              // Base method
        .productIsCreated()             // Custom method
        .productNameIs("Test Product")  // Custom method
        .messageIs("ok")                // Base method
        .assertAll();                   // MUST call at end
```

---

## Data-Driven Testing

### Using TestNG DataProvider

#### Method 1: Inline DataProvider

```java
@DataProvider(name = "validProducts")
public Object[][] validProductData() {
    return new Object[][] {
        {"Laptop", "Electronics", 999.99},
        {"Phone", "Electronics", 599.99},
        {"Desk", "Furniture", 299.99}
    };
}

@Test(dataProvider = "validProducts")
public void testCreateProduct(String name, String category, Double price) {
    // Test logic
}
```

#### Method 2: JSON DataProvider (Recommended)

**JSON File**: `src/test/resources/test-data/qa/product-data.json`
```json
{
    "productData": [
        {"productName": "Laptop", "category": "Electronics", "price": 999.99},
        {"productName": "Phone", "category": "Electronics", "price": 599.99}
    ]
}
```

**Test Class**:
```java
@DataProvider(name = "productDataProvider")
public Object[][] getProductData() {
    String environment = ConfigFactory.getConfig().environment();
    String filePath = String.format("test-data/%s/product-data.json", environment);
    ProductDataWrapper wrapper = JsonDataReader.readJsonFile(filePath, ProductDataWrapper.class);
    return wrapper.getProductData().stream()
            .map(data -> new Object[]{data})
            .toArray(Object[][]::new);
}

@Test(dataProvider = "productDataProvider")
public void testWithJsonData(ProductData data) {
    // Use data.getProductName(), data.getCategory(), etc.
}
```

---

## Test Groups & Organization

### Test Group Categories

| Group Name | Purpose |
|------------|---------|
| `Smoke` | Quick sanity tests (run first) |
| `Regression` | Full regression suite |
| `E2E` | End-to-end workflows |
| `NegativeTests` | Error handling tests |
| `DataDriven` | Data provider tests |
| `<Module>Regression` | Module-specific tests (e.g., `MenuRegression`, `storeFrontRegression`) |

### Defining Test Groups

```java
@Test(groups = {"Smoke", "ProductRegression"})
public void testCreateProduct() {
    // Test logic
}
```

### Running Specific Groups

```bash
# Run only Smoke tests
mvn clean test -Dgroups=Smoke

# Run multiple groups
mvn clean test -Dgroups=Smoke,Regression

# Exclude groups
mvn clean test -DexcludedGroups=NegativeTests
```

### TestNG XML Configuration

Create `testng.xml`:

```xml
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">
<suite name="Eatsure API Test Suite" parallel="tests" thread-count="5">
    
    <test name="Smoke Tests">
        <groups>
            <run>
                <include name="Smoke"/>
            </run>
        </groups>
        <packages>
            <package name="com.rebelfoods.eatsure.tests.*"/>
        </packages>
    </test>
    
    <test name="Regression Tests">
        <groups>
            <run>
                <include name="Regression"/>
            </run>
        </groups>
        <packages>
            <package name="com.rebelfoods.eatsure.tests.*"/>
        </packages>
    </test>
    
</suite>
```

Run with:
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

---

## Running Tests

### Maven Commands

```bash
# Run all tests
mvn clean test

# Run specific test class
mvn clean test -Dtest=GetStoreDataTests

# Run specific test method
mvn clean test -Dtest=GetStoreDataTests#testGetStoreDataWithValidCoordinates

# Run with specific groups
mvn clean test -Dgroups=Smoke

# Run with environment override
mvn clean test -Denvironment=staging

# Run with API logs enabled
mvn clean test -DenableAPILogs=true

# Parallel execution
mvn clean test -Dparallel=tests -DthreadCount=5

# Run specific suite
mvn clean test -DsuiteXmlFile=testng.xml
```

### IDE Execution

**IntelliJ IDEA:**
1. Right-click on test class/method → Run
2. Right-click on package → Run All Tests
3. Use TestNG plugin for advanced options

**Eclipse:**
1. Right-click → Run As → TestNG Test
2. Configure Run Configurations for custom parameters

---

## Reporting

### Allure Reports

#### Generate Report

```bash
# Run tests
mvn clean test

# Generate Allure report
mvn allure:report

# Open report in browser
mvn allure:serve
```

#### Report Features

- Test execution trends
- Test categories and severities
- Step-by-step test execution
- Request/Response details (via AllureRestAssured filter)
- Failure screenshots and logs
- Test duration and timing

#### Allure Annotations

```java
@Feature("Product Management")           // Feature grouping
@Severity(SeverityLevel.CRITICAL)        // Test priority
@Step("Create product with valid data")  // Step description
public void testCreateProduct() {
    // Test logic
}
```

---

## Best Practices

### 1. API Class Design
- ✅ One API class per module (e.g., `MenuAPI`, `GetStoreDataAPI`)
- ✅ Use builder pattern for authentication: `MenuAPI.useAs(UserType)`
- ✅ Static methods for non-authenticated endpoints
- ✅ Instance methods for authenticated endpoints
- ✅ Always return `Response` object

### 2. Request Building
- ✅ Use dedicated builder classes (e.g., `MenuRequestBuilder`)
- ✅ Provide multiple builder methods for different scenarios
- ✅ Use Podam for auto-generating test data
- ✅ Use Lombok annotations to reduce boilerplate

### 3. Assertions
- ✅ Create custom assertion classes for each API module
- ✅ Extend `VerifyResponse<T>`
- ✅ Use fluent interface (return `this`)
- ✅ Use `@Step` annotations for Allure reporting
- ✅ Always call `.assertAll()` at the end
- ✅ Use `softAssertions` to collect multiple failures

### 4. Test Organization
- ✅ Separate positive and negative tests
- ✅ Use meaningful test groups
- ✅ Add clear test descriptions
- ✅ Use appropriate severity levels
- ✅ Log important steps with SLF4J

### 5. Configuration
- ✅ Store API endpoints in `api.properties`
- ✅ Store common config in `config.properties`
- ✅ Use Owner library for config management
- ✅ Never hardcode URLs or credentials

### 6. Test Data
- ✅ Use JSON files for data-driven testing
- ✅ Organize test data by environment
- ✅ Use DataProvider for multiple scenarios
- ✅ Include both positive and negative test data

### 7. Logging
- ✅ Use SLF4J with Logback
- ✅ Log test start and completion
- ✅ Log important step details
- ✅ Use `.log().ifValidationFails()` for requests
- ✅ Use `.log().ifError()` for responses

### 8. Code Quality
- ✅ Follow naming conventions
- ✅ Keep methods focused and small
- ✅ Use meaningful variable names
- ✅ Add comments for complex logic only
- ✅ Make utility classes `final` with private constructors

### 9. Testing Strategy
- ✅ Cover positive scenarios
- ✅ Cover negative scenarios (invalid data, missing fields)
- ✅ Cover boundary cases
- ✅ Write E2E tests for critical workflows
- ✅ Use data-driven approach for similar scenarios

### 10. Maintenance
- ✅ Keep dependencies up to date
- ✅ Review and refactor regularly
- ✅ Document complex scenarios
- ✅ Use version control effectively
- ✅ Write reusable utility methods

---

## Common Patterns Reference

### API Request Pattern
```java
return given()
        .spec(SpecFactory.getSpecFor(this.userType).build())
        .basePath(ApiConfigFactory.getConfig().v2())
        .body(request)
        .log().ifValidationFails()
        .when()
        .post(ApiConfigFactory.getConfig().endpoint())
        .then()
        .log().ifError()
        .extract()
        .response();
```

### Test Pattern
```java
@Test(groups = {"Module", "Category"}, description = "Description")
@Severity(SeverityLevel.CRITICAL)
public void testName() {
    // Arrange
    Request request = Builder.getDefault();
    
    // Act
    Response response = API.method(request);
    
    // Assert
    VerifyResponse.assertThat(response)
            .statusCodeIs(200)
            .customAssertion()
            .assertAll();
}
```

### DataProvider Pattern
```java
@DataProvider(name = "dataProvider")
public Object[][] getData() {
    String env = ConfigFactory.getConfig().environment();
    String path = String.format("test-data/%s/data.json", env);
    Wrapper wrapper = JsonDataReader.readJsonFile(path, Wrapper.class);
    return wrapper.getData().stream()
            .map(d -> new Object[]{d})
            .toArray(Object[][]::new);
}
```

---

## Troubleshooting

### Issue: Tests not discovering
**Solution**: Ensure test classes are in `src/test/java` and methods have `@Test` annotation

### Issue: Configuration not loading
**Solution**: Check file path in `@Config.Sources` and ensure file exists

### Issue: Lombok not working
**Solution**: Install Lombok plugin in IDE and enable annotation processing

### Issue: Allure report not generating
**Solution**: Ensure `allure-results` directory exists and contains test results

### Issue: Parallel execution issues
**Solution**: Ensure tests are thread-safe; avoid shared mutable state

---

## Summary Checklist for Adding New API Tests

- [ ] Add API endpoints to `api.properties`
- [ ] Add configuration methods to `ApiConfig.java`
- [ ] Create request/response entity POJOs with Lombok annotations
- [ ] Create request builder class with multiple builder methods
- [ ] Create API class with builder pattern (`useAs()`)
- [ ] Create custom assertion class extending `VerifyResponse`
- [ ] Create test data JSON file (if using DataProvider)
- [ ] Create test class with positive tests
- [ ] Add negative test cases
- [ ] Add data-driven tests (optional)
- [ ] Add E2E test for complete workflow (optional)
- [ ] Add appropriate test groups and severity
- [ ] Add logging for important steps
- [ ] Run tests and verify Allure report

---

## Support & Contact

For questions or issues, contact:
- **Author**: karan.sonkar@rebelfoods.com
- **Repository**: https://bitbucket.org/faasos/eatsure-api-qa-automation/

---

**Happy Testing! 🚀**
