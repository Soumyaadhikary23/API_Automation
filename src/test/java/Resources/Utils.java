package Resources;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

public class Utils {
  public static   RequestSpecification req;
    ResponseSpecification respSpec;
    private static PrintStream log;

public RequestSpecification requestSpecification() throws IOException {
    // Initialize log only once
    if(log == null) {
        log = new PrintStream(Files.newOutputStream(Paths.get("logging.txt")));
    }
    
    // Always create a fresh RequestSpecification to avoid token conflicts
    req = new RequestSpecBuilder().setBaseUri(getGlobalValue("baseURL"))
            .addQueryParam("app_version", getGlobalValue("appversion"))
            .addQueryParam("device_id", getGlobalValue("deviceid"))
            .addQueryParam("client_os", getGlobalValue("clientOS"))
            .addFilter(RequestLoggingFilter.logRequestTo(log))
            .addFilter(ResponseLoggingFilter.logResponseTo(log))
            .addHeader("Content-Type", "application/json")
            .addHeader("Client-Os", getGlobalValue("clientOS")).build();
    return req;
    }

    public ResponseSpecification responseSpecification() {

        respSpec = new ResponseSpecBuilder()
                .expectStatusCode(200).build();
        return respSpec;
    }

    public static String getGlobalValue(String key) throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("D:\\INTELIJE\\EatsureTestApi\\src\\test\\java\\Resources\\Global.properties");
        prop.load(fis);
       return prop.getProperty(key);

    }

    public String getJsonPath(Response response, String key){
        String resp= response.asString();
       JsonPath js = new JsonPath(resp);
        System.out.println("Actual Response: " + resp);  // Debug

        if (!resp.trim().startsWith("{") && !resp.trim().startsWith("[")) {
            throw new RuntimeException("Response is not JSON: " + resp);
        }

        Object value = js.get(key);
        if (value == null) {
            return null;  // Return null instead of throwing NPE
        }
        return value.toString();
    }
}
