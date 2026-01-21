# Eatsure API Test Automation Framework

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-blue.svg)](https://maven.apache.org/)
[![RestAssured](https://img.shields.io/badge/RestAssured-5.5.0-green.svg)](https://rest-assured.io/)
[![TestNG](https://img.shields.io/badge/TestNG-7.10.2-red.svg)](https://testng.org/)
[![Allure](https://img.shields.io/badge/Allure-2.29.1-yellow.svg)](https://docs.qameta.io/allure/)

## 📋 Overview

Enterprise-grade **REST API Test Automation Framework** for the **Eatsure Platform** at Rebel Foods. Built with industry best practices using RestAssured, TestNG, and Maven, this framework provides comprehensive API testing capabilities across multiple modules including store management, menu operations, order processing, and customer services.

### Key Features

✅ **Modern Tech Stack**: Java 17, RestAssured 5.5.0, TestNG 7.10.2  
✅ **Fluent Assertions**: Custom AssertJ-based validation framework  
✅ **Data-Driven Testing**: JSON-based DataProvider support  
✅ **Configuration Management**: Owner library for multi-source configs  
✅ **Builder Pattern**: Simplified API and request construction  
✅ **Allure Reporting**: Rich HTML reports with step-by-step execution  
✅ **Parallel Execution**: TestNG parallel test execution support  
✅ **Type Safety**: Lombok-powered POJOs with compile-time validation  

---

## 📚 Documentation

This framework provides **three comprehensive guides** for different audiences:

| Guide | Audience | Purpose |
|-------|----------|---------|
| **[This README](#quick-start)** | Quick reference | Setup, running tests, basic examples |
| **[README_DEVELOPER_GUIDE.md](./docs/README_DEVELOPER_GUIDE.md)** | Human developers | Complete step-by-step tutorial for adding API tests |
| **[README_AGENTIC_IDE_GUIDE.md](./docs/README_AGENTIC_IDE_GUIDE.md)** | AI-powered IDEs | Sequential implementation guide from cURL to tests |

---

## 🚀 Quick Start

### Prerequisites

- **JDK 17** or higher
- **Maven 3.6+**
- **Git**
- **IDE**: IntelliJ IDEA or Eclipse with Lombok plugin

### Installation

```bash
# 1. Clone repository
git clone git@bitbucket.org:faasos/eatsure-api-qa-automation.git
cd eatsure-api-qa-automation

# 2. Install dependencies
mvn clean install -DskipTests

# 3. Verify setup
mvn clean test -Dgroups=Smoke
```

### Setup Lombok in IDE

**IntelliJ IDEA:**
1. Go to `File → Settings → Plugins`
2. Search for "Lombok" and install
3. Enable annotation processing: `Settings → Build → Compiler → Annotation Processors`

**Eclipse:**
1. Download `lombok.jar` from https://projectlombok.org/download
2. Run: `java -jar lombok.jar`
3. Select Eclipse installation and install

---

## 🏗️ Framework Architecture

```
eatsure-api-qa-automation/
├── src/main/java/com/rebelfoods/eatsure/
│   ├── api/              # API classes (StoreAPI, MenuAPI, etc.)
│   ├── builders/         # Request builders
│   ├── config/           # Configuration management (Owner library)
│   ├── entities/         # Request/Response POJOs
│   ├── auth/             # Authentication utilities
│   ├── baseSpec/         # RestAssured request specs
│   └── utils/            # Utility classes
│
├── src/test/java/com/rebelfoods/eatsure/
│   ├── asserts/          # Custom assertion classes
│   ├── tests/            # Test classes
│   ├── listeners/        # TestNG listeners
│   └── utils/            # Test utilities
│
└── src/test/resources/
    ├── config.properties     # Common configuration
    ├── api.properties        # API endpoints
    └── test-data/            # JSON test data files
        └── qa/
            └── store-data.json
```

### Design Patterns

1. **API Object Model**: One class per module (e.g., `StoreAPI.java`)
2. **Builder Pattern**: Fluent API construction (`StoreAPI.useAs(UserType.STOREMANAGER)`)
3. **Fluent Assertions**: Chainable validations (`assertThat(response).statusCodeIs(200).assertAll()`)
4. **Factory Pattern**: Configuration and authentication management
5. **Data-Driven**: JSON + TestNG DataProvider

---

## 🏃 Running Tests

### Basic Commands

```bash
# Run all tests
mvn clean test

# Run specific test class
mvn clean test -Dtest=GetStoreDataTests

# Run specific test method
mvn clean test -Dtest=GetStoreDataTests#testGetStoreDataWithValidCoordinates

# Run with test groups
mvn clean test -Dgroups=Smoke
mvn clean test -Dgroups=storeFrontRegression,getStoreTests
mvn clean test -DexcludedGroups=NegativeTests

# Run with environment override
mvn clean test -Denvironment=staging

# Run with API logs enabled
mvn clean test -DenableAPILogs=true

# Parallel execution
mvn clean test -Dparallel=tests -DthreadCount=5
```

### IDE Execution

**IntelliJ IDEA:**
- Right-click on test class → Run
- Right-click on test method → Run
- Right-click on package → Run All Tests

**Using TestNG XML:**
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

---

## 📊 Reporting

### Allure Reports

```bash
# Generate and view report
mvn clean test
mvn allure:serve

# Generate static report
mvn allure:report
# Report location: target/site/allure-maven-plugin/index.html
```

**Report Features:**
- Test execution trends and statistics
- Step-by-step test execution with @Step annotations
- Request/Response details
- Test duration and timing
- Failure screenshots and logs
- Test categories by severity and features

---

## 📝 Quick Example

### 1. API Class Pattern

```java
public final class GetStoreDataAPI {
    private GetStoreDataAPI() {
    }
    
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

### 2. Custom Assertion Pattern

```java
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
}
```

### 3. Test Pattern

```java
@Feature("Store Management")
@Slf4j
public class GetStoreDataTests {
    
    @Test(groups = {"storeFrontRegression", "Smoke"}, 
          description = "Verify get store data API")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetStoreData() {
        log.info("=== Test: Get Store Data ===");
        
        // Arrange
        String latitude = "12.9716";
        String longitude = "77.5946";
        
        // Act
        Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, latitude, longitude);
        
        // Assert
        VerifyGetStoreDataResponse.assertThat(response)
                .statusCodeIs(200)
                .storesArrayIsNotNull()
                .assertAll();
        
        log.info("Store data retrieved successfully");
    }
}
```

### 4. Data-Driven Test Pattern

```java
@DataProvider(name = "loginDataProvider")
public Object[][] getLoginData() {
    String environment = ConfigFactory.getConfig().environment();
    String filePath = String.format("test-data/%s/login-data.json", environment);
    LoginDataWrapper wrapper = JsonDataReader.readJsonFile(filePath, LoginDataWrapper.class);
    return wrapper.getLoginData().stream()
            .map(data -> new Object[]{data})
            .toArray(Object[][]::new);
}

@Test(dataProvider = "loginDataProvider", 
      groups = {"LoginRegression"})
@Severity(SeverityLevel.CRITICAL)
public void testLoginWithDataProvider(LoginData data) {
    log.info("Testing login for role: {}", data.getRole());
    
    Response response = LoginApi.post(
        LoginRequest.getLoginRequest(
            data.getUserData(), 
            data.getUsername(), 
            data.getPassword()
        )
    );
    
    VerifyLoginResponse.assertThat(response)
            .statusCodeIs(200)
            .userTokenIsNotNull()
            .assertAll();
}
```

---

## 🔧 Configuration

### config.properties
```properties
environment=qa
enableAPILogs=false
```

### api.properties
```properties
store_front=/storefront
get_store_data=/get_store_data
get_menu=/get_menu
place_order=/place_order
```

### Reading Configuration

```java
// Framework config
String env = ConfigFactory.getConfig().environment();

// API config
String endpoint = ApiConfigFactory.getConfig().getStoreData();
```

### Runtime Overrides

```bash
mvn clean test -Denvironment=staging -DenableAPILogs=true
```

---

## 📖 Adding New API Tests

For **human developers**, follow the comprehensive step-by-step guide:
👉 **[README_DEVELOPER_GUIDE.md](./docs/README_DEVELOPER_GUIDE.md)**

For **AI-powered IDEs** (Windsurf, Cursor, GitHub Copilot) to auto-generate tests from cURL:
👉 **[README_AGENTIC_IDE_GUIDE.md](./docs/README_AGENTIC_IDE_GUIDE.md)**

### Quick Checklist

- [ ] Add endpoint to `api.properties`
- [ ] Update `ApiConfig.java`
- [ ] Create request entity POJOs
- [ ] Create request builder
- [ ] Create API class
- [ ] Create custom assertion class
- [ ] Create test class with tests
- [ ] Add test data JSON (optional)
- [ ] Run and verify tests

---

## 🧪 Test Categories

| Group | Purpose | Example |
|-------|---------|---------|
| `Smoke` | Quick sanity tests | Basic endpoint validation |
| `Regression` | Full test suite | All module tests |
| `E2E` | End-to-end workflows | Complete business flows |
| `NegativeTests` | Error handling | Invalid inputs, missing fields |
| `DataDriven` | Multiple scenarios | JSON-based test data |
| `{Module}Regression` | Module-specific | `storeFrontRegression`, `menuRegression` |

---

## 🎯 Best Practices

### ✅ DO

- Use builder pattern for API classes
- Create dedicated request builders
- Use fluent assertions with `.assertAll()`
- Add meaningful test descriptions
- Log important test steps
- Use TestNG groups for organization
- Store test data in JSON files
- Use appropriate severity levels

### ❌ DON'T

- Hardcode URLs or credentials
- Skip `.assertAll()` in assertions
- Use magic numbers or strings
- Create tests without groups
- Leave tests without descriptions
- Ignore logging best practices
- Duplicate test data across files

---

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Programming language |
| Maven | 3.6+ | Build tool |
| RestAssured | 5.5.0 | API testing library |
| TestNG | 7.10.2 | Testing framework |
| Allure | 2.29.1 | Reporting |
| Lombok | 1.18.36 | Boilerplate reduction |
| Owner | 1.0.12 | Configuration management |
| AssertJ | 3.26.3 | Fluent assertions |
| Podam | 8.0.0 | Test data generation |
| Jackson | 2.18.2 | JSON processing |

---

## 📞 Support

- **Author**: karan.sonkar@rebelfoods.com
- **Repository**: https://bitbucket.org/faasos/eatsure-api-qa-automation/
- **Internal Wiki**: [Eatsure API Automation Documentation]

---

## 📄 License

Internal use only - Rebel Foods © 2026

---

## 🔗 Quick Links

- **[Developer Guide](./docs/README_DEVELOPER_GUIDE.md)** - Complete tutorial for adding API tests
- **[Agentic IDE Guide](./docs/README_AGENTIC_IDE_GUIDE.md)** - Guide for AI-powered test generation
- **[Allure Documentation](https://docs.qameta.io/allure/)** - Reporting framework
- **[RestAssured Documentation](https://rest-assured.io/)** - API testing library
- **[TestNG Documentation](https://testng.org/)** - Testing framework
- **[Owner Documentation](http://owner.aeonbits.org/)** - Configuration management

---

**Happy Testing! 🚀**
