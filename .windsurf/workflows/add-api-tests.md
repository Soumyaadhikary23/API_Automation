---
description: Add API tests for a new endpoint given a cURL command and sample response
---

# Add API Tests for a New Endpoint

When the user provides a **cURL command** and **sample response** for a new API endpoint, follow these steps **in order**. Do NOT skip steps. Verify actual API responses with `curl` before writing test data.

---

## Step 1: Analyze the cURL and Response

- Identify: **HTTP method**, **base path**, **endpoint path**, **query params**, **headers**, **request body** (if POST/PUT)
- From the sample response: identify **top-level fields**, **nested objects/arrays**, **required fields**, **field types**, **nullable fields**
- Note which query params are required vs optional

## Step 2: Check Existing Config

- Read `src/test/resources/api.properties` — check if base path segments already exist (e.g., `v3`, `mami`)
- Read `src/main/java/com/rebelfoods/eatsure/config/ApiConfig.java` — check if config keys exist
- **Add only missing** config keys and properties

## Step 3: Create the API Class

- Path: `src/main/java/com/rebelfoods/eatsure/api/{module}/{EndpointName}API.java`
- Use `SpecFactory.getForThanos()` for request spec
- Build `basePath` from `ApiConfig` keys (e.g., `v3() + mami()`)
- Add all query params from cURL as method parameters
- Add `anakin` from config: `ApiConfigFactory.getConfig().anakin()`
- **Make boolean/toggle params configurable** (not hardcoded) — e.g., `sub_categories`
- Log on validation failure and error

## Step 4: Create the Test Data POJO

- Path: `src/main/java/com/rebelfoods/eatsure/pojo/testdata/{module}/{EndpointName}TestData.java`
- Use `@Data`, `@JsonIgnoreProperties(ignoreUnknown = true)`, `@JsonProperty`
- Fields:
  - `testName` (String) — descriptive test name
  - `testType` (String) — `mustHave`, `goodToHave`, `schema`, `negative`
  - All **request params** (String for IDs, Boolean for toggles)
  - `expectedStatusCode` (Integer)
  - All **expected response values** for assertions (e.g., `expectedCollectionName`, `expectedBrandName`)
  - `expectedErrorCode` (Integer) — for negative 400 tests
  - `expectedErrorMessage` (String) — for negative 400 tests
  - `validateResponseBody` (Boolean) — flag to control error body validation in negative tests
- Also create `{EndpointName}TestDataWrapper.java` with `List<{EndpointName}TestData> testData`

## Step 5: Create the Test Data JSON

- Path: `src/test/resources/test-data/qa/{endpointName}TestData.json`
- **Before writing**: `curl` every scenario to get **actual status codes and response bodies**
- Categories:
  - **mustHave** (3 per platform: Android, iOS, Web): Core field validations, correct values
  - **goodToHave** (3 per platform): Secondary fields, optional objects, tags
  - **schema** (3 per platform): JSON schema validation
  - **negative** (7-11 cases): Edge cases per parameter
    - Invalid/non-existent value
    - Non-numeric value (for numeric params)
    - Negative value
    - Empty string
    - Invalid combinations
    - Edge cases for boolean/toggle params
- **Always verify `expectedStatusCode` with actual `curl`** — never assume

## Step 6: Create the DataProvider

- Path: `src/test/java/com/rebelfoods/eatsure/dataproviders/{Module}DataProvider.java`
- If file exists, **add methods** to existing class
- One `@DataProvider` method per `testType`: `mustHave{Endpoint}Data`, `goodToHave{Endpoint}Data`, `schema{Endpoint}Data`, `negative{Endpoint}Data`
- Filter by `testType` from the JSON wrapper

## Step 7: Create the JSON Schema

- Path: `src/test/resources/schemas/{endpoint-name}-schema.json`
- Derive from the sample response structure
- Use `"type": ["string", "null"]` for nullable fields
- Include `required` arrays for mandatory fields

## Step 8: Create the Assertion Class

- Path: `src/test/java/com/rebelfoods/eatsure/asserts/{module}/Verify{EndpointName}Response.java`
- Extend `VerifyResponse<Verify{EndpointName}Response>`
- **Rules for assertion methods:**
  - Every method returns `this` for fluent chaining
  - Use `softAssertions` (not hard assertions) — collect all failures
  - Assert `isNotNull().isNotEmpty()` on lists/arrays before iterating
  - **Skip collections with empty/null nested arrays** using `if (list == null || list.isEmpty()) continue;` — some collections may not have products, combos, etc.
  - For `error_code` field: cast with `(Object)` to avoid ambiguous `assertThat`
  - For error messages: use `.contains()` not `.isEqualTo()` (API adds dynamic Trace IDs)
  - Use `@Step` annotation with descriptive message and param placeholders
  - Use `@SuppressWarnings("unchecked")` for generic casts
- **Method categories:**
  - **Structural**: array not empty, required fields present
  - **Value**: correct store_id, brand_id, brand_name across all collections
  - **Range**: price >= 0, flags in (0, 1)
  - **Conditional**: `verifyX(boolean expected)` pattern for toggleable features (e.g., sub_categories)
  - **Error**: error_code and message validation

## Step 9: Create the Test Class

- Path: `src/test/java/com/rebelfoods/eatsure/tests/{module}/{EndpointName}Tests.java`
- Annotations: `@Feature`, `@Slf4j`, `@Test(groups = {...})`
- **4 test methods:**
  1. `testWithValidData` (mustHave) — `@Severity(CRITICAL)`: status, response time, all structural + value assertions
  2. `testGoodToHaveValidations` (goodToHave) — `@Severity(NORMAL)`: secondary fields, optional objects
  3. `testNegativeScenarios` (negative) — `@Severity(NORMAL)`: status code + conditional error body validation using `validateResponseBody` flag
  4. `testSchemaValidation` (schema) — `@Severity(CRITICAL)`: status + schema match

## Step 10: Run and Fix

// turbo
1. Run: `mvn clean test -Dgroups={regressionGroup}`
2. For each failure:
   - If **status code mismatch**: `curl` to get actual status code, update test data
   - If **field value mismatch**: `curl` to get actual value, update test data
   - If **NPE on nested array**: add `null/empty` guard with `continue` in the iteration loop
   - If **error body mismatch**: `curl` to get actual error format, update assertion method and test data
3. Re-run until 0 failures

---

## Key Lessons (from get_products)

- **Not all collections have products** — some only have combos or sub_categories. Always guard with `if (products == null || products.isEmpty()) continue;`
- **Not all collections have sub_categories** — use conditional `verifySubCategories(boolean)` pattern
- **API error format**: `{"status":"failed","message":"...","error_code":400}` — some 400s return `{}` (empty JSON)
- **Error messages have dynamic Trace IDs** — use `.contains()` for matching
- **`client_os`, `device_id` edge cases often return 200**, not 400 — always verify with curl
- **Split base path** into reusable config keys (e.g., `v3` + `mami` separately)
