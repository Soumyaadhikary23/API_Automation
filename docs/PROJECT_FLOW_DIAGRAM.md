# Eatsure API QA Automation - Project Flow Diagrams

This document gives a quick visual understanding of how this API automation framework is organized and how data moves from JSON test data to API response validation.

## 1. Big Picture

```mermaid
flowchart TD
    dev["Developer / CI"] --> mvn["Maven<br/>mvn clean test"]
    mvn --> surefire["Maven Surefire Plugin"]
    surefire --> testng["TestNG Runner"]
    testng --> listener["TestMethodListener<br/>adds test name to logs"]
    testng --> tests["Test Classes<br/>src/test/java/.../tests"]

    tests --> providers["DataProviders<br/>src/test/java/.../dataproviders"]
    providers --> json["Environment Test Data<br/>src/test/resources/test-data/qa or staging"]
    json --> pojoData["Test Data POJOs<br/>src/main/java/.../pojo/testdata"]
    pojoData --> tests

    tests --> apiClasses["API Classes<br/>src/main/java/.../api"]
    apiClasses --> spec["SpecFactory<br/>base URI, headers, logging, Allure filter"]
    apiClasses --> apiConfig["ApiConfigFactory<br/>endpoint paths"]
    spec --> envConfig["StagingConfigFactory<br/>environment base URL"]
    spec --> frameworkConfig["ConfigFactory<br/>environment and API logging flag"]
    apiConfig --> apiProps["api.properties"]
    envConfig --> envProps["qa-config.properties<br/>staging-config.properties"]
    frameworkConfig --> configProps["config.properties"]

    apiClasses --> rest["RestAssured"]
    rest --> eatsure["Eatsure / Thanos APIs"]
    eatsure --> response["HTTP Response"]
    response --> asserts["Assertion Classes<br/>src/test/java/.../asserts"]
    asserts --> schemas["JSON Schemas<br/>src/test/resources/schemas"]
    asserts --> allure["Allure Results<br/>target/allure-results"]
    testng --> reports["TestNG / Maven Result"]
```

## 2. Runtime Data Flow

This is the most important flow to understand when reading or debugging a test.

```mermaid
sequenceDiagram
    participant CI as Developer or CI
    participant Maven as Maven
    participant TestNG as TestNG
    participant DP as DataProvider
    participant JSON as Test Data JSON
    participant Test as Test Class
    participant API as API Class
    participant Config as Config Factories
    participant Spec as SpecFactory
    participant Service as Eatsure API
    participant Assert as Verify Response
    participant Report as Allure and Logs

    CI->>Maven: Run mvn clean test
    Maven->>TestNG: Start tests through Surefire
    TestNG->>DP: Ask for dataProvider data
    DP->>Config: Read environment from ConfigFactory
    Config-->>DP: qa / staging
    DP->>JSON: Load test-data/{environment}/file.json
    JSON-->>DP: Raw scenario data
    DP-->>TestNG: Java POJO test data objects
    TestNG->>Test: Execute @Test method with testData
    Test->>API: Call API method with testData values
    API->>Config: Read API path and base path
    API->>Spec: Build request spec
    Spec->>Config: Read base URL and logging flag
    API->>Service: Send HTTP request using RestAssured
    Service-->>API: Return HTTP response
    API-->>Test: Response object
    Test->>Assert: Validate status, body, schema, response time
    Assert->>Report: Add Allure steps and assertion result
    TestNG->>Report: Final test status
```

## 3. Package Responsibility Map

```mermaid
flowchart LR
    subgraph main["src/main/java/com/rebelfoods/eatsure"]
        api["api<br/>RestAssured request methods"]
        auth["auth<br/>token and user helpers"]
        baseSpec["baseSpec<br/>common request and response specs"]
        builders["builders<br/>request object builders"]
        config["config<br/>Owner config interfaces"]
        configFactory["config/factory<br/>cached config access"]
        constants["constants<br/>shared constants"]
        requestPojo["pojo/request<br/>request body models"]
        dataPojo["pojo/testdata<br/>JSON test data models"]
    end

    subgraph test["src/test/java/com/rebelfoods/eatsure"]
        tests["tests<br/>TestNG test cases"]
        dataproviders["dataproviders<br/>load and filter JSON data"]
        asserts["asserts<br/>fluent response validations"]
        listeners["listeners<br/>TestNG lifecycle hooks"]
        testUtils["utils<br/>test helpers"]
    end

    subgraph resources["src/test/resources"]
        props["*.properties<br/>environment and endpoint config"]
        testData["test-data<br/>qa and staging JSON data"]
        schemas["schemas<br/>JSON schema validation files"]
        allureProps["allure.properties<br/>report settings"]
    end

    tests --> dataproviders
    dataproviders --> testData
    dataproviders --> dataPojo
    tests --> api
    api --> baseSpec
    api --> configFactory
    api --> requestPojo
    api --> builders
    configFactory --> config
    config --> props
    tests --> asserts
    asserts --> schemas
    listeners --> tests
```

## 4. API Request Construction Flow

```mermaid
flowchart TD
    test["Test method<br/>example: GetMasterConfigTests"] --> call["Calls API method<br/>GetMasterConfigAPI.get(...)"]
    call --> given["RestAssured given(...)"]
    given --> spec["SpecFactory.getForThanos().build()"]
    spec --> baseUri["Base URI<br/>qa.thanos.url from qa-config.properties"]
    spec --> headers["Common headers<br/>Accept: */*"]
    spec --> allureFilter["AllureRestAssured filter"]
    spec --> logFlag["enableAPILogs from config.properties"]

    call --> basePath["basePath<br/>v3 + mami"]
    call --> queryParams["query params<br/>client_os, store_id, anakin"]
    call --> endpoint["endpoint<br/>GET_MASTER_CONFIG from api.properties"]

    baseUri --> request["Final HTTP request"]
    headers --> request
    basePath --> request
    queryParams --> request
    endpoint --> request
    allureFilter --> request
    logFlag --> request

    request --> service["https://thanos.qa.faasos.io/v3/mami/get_master_config.json"]
    service --> response["Response object"]
```

## 5. Test Data Flow

```mermaid
flowchart TD
    env["config.properties<br/>environment=qa"] --> configFactory["ConfigFactory.getConfig().environment()"]
    configFactory --> path["Build file path<br/>src/test/resources/test-data/qa/*.json"]
    path --> json["JSON test data file"]
    json --> mapper["Jackson ObjectMapper"]
    mapper --> wrapper["Wrapper POJO<br/>example: GetMasterConfigTestDataWrapper"]
    wrapper --> filter["Filter by testType<br/>mustHave / goodToHave / negative / schema"]
    filter --> objectArray["Object[][] for TestNG"]
    objectArray --> testMethod["@Test method receives<br/>GetMasterConfigTestData"]
    testMethod --> apiCall["API call parameters"]
```

## 6. Response Validation Flow

```mermaid
flowchart TD
    response["RestAssured Response"] --> baseAssert["VerifyResponse base class"]
    response --> moduleAssert["Module assertion class<br/>example: VerifyMasterConfigResponse"]

    baseAssert --> status["statusCodeIs(...)"]
    baseAssert --> contains["containsValue(...)"]
    baseAssert --> responseTime["responseTimeIsLessThan(...)"]
    baseAssert --> schemaBase["matchesSchema(...)"]

    moduleAssert --> businessRules["API specific checks<br/>status, messages, required fields"]
    moduleAssert --> schema["validateSchema()"]
    schema --> schemaFile["src/test/resources/schemas/*.json"]

    status --> result["Soft / hard assertion result"]
    contains --> result
    responseTime --> result
    schemaBase --> result
    businessRules --> result
    schemaFile --> result

    result --> assertAll["assertAll() in tests<br/>collects final failures"]
    result --> allure["Allure @Step reporting"]
```

## 7. Current API Modules

```mermaid
flowchart TD
    root["Eatsure API Tests"]
    root --> storefront["Storefront"]
    root --> mami["MAMI"]
    root --> customer["Customer"]
    root --> cart["Cart"]

    storefront --> getStore["GetStoreDataV4"]
    storefront --> productDetails["ProductDetails"]
    storefront --> customization["ProductCustomization"]
    storefront --> customerDetails["GetCustomerAllDetails"]
    storefront --> loyalty["LoyaltyV3"]

    mami --> getProducts["GetProducts"]
    mami --> masterConfig["GetMasterConfig"]

    customer --> generateOtp["GenerateOtp"]
    customer --> verifyOtp["VerifyOtp"]

    cart --> cancellation["GetCancellationPolicy"]
```

## 8. How To Read Any Test Quickly

1. Start from the test class in `src/test/java/com/rebelfoods/eatsure/tests/{module}`.
2. Check the `@Test` annotation to see groups, description, and DataProvider.
3. Open the DataProvider to see which JSON file is loaded.
4. Open the matching `src/test/resources/test-data/{environment}` JSON file to understand input and expected values.
5. Open the API class in `src/main/java/com/rebelfoods/eatsure/api/{module}` to see the HTTP method, base path, endpoint, headers, and query/body parameters.
6. Open `src/test/resources/api.properties` to resolve endpoint keys.
7. Open the assertion class in `src/test/java/com/rebelfoods/eatsure/asserts/{module}` to see exactly what response checks are performed.
8. If schema validation is used, open the matching file in `src/test/resources/schemas`.

## 9. One-Line Flow Summary

```text
Maven -> TestNG -> DataProvider -> JSON test data -> Test method -> API class -> SpecFactory + Config -> RestAssured -> Eatsure API -> Response -> Assertions + Schema -> Allure/TestNG report
```
