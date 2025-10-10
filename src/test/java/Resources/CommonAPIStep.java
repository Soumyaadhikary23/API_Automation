package Resources;




import Resources.Enum;
import Resources.Utils;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

    public class CommonAPIStep extends Utils {

        public static RequestSpecification request;
        public static Response response;

        @When("the user calls {string} API with {string} request")
        public void theUserCallsAPIWithRequest(String resource, String method) {
            Enum resourceApi = Enum.valueOf(resource);

            if (method.equalsIgnoreCase("GET")) {
                response = request.when().get(resourceApi.getResource());
            } else if (method.equalsIgnoreCase("POST")) {
                response = request.when().post(resourceApi.getResource());
            } else if (method.equalsIgnoreCase("PUT")) {
                response = request.when().put(resourceApi.getResource());
            } else if (method.equalsIgnoreCase("DELETE")) {
                response = request.when().delete(resourceApi.getResource());
            } else {
                throw new RuntimeException("Unsupported method: " + method);
            }
        }

        public static Response getResponse() {
            return response;
        }

        public static void setRequest(RequestSpecification req) {
            request = req;
        }

        public static RequestSpecification getRequest() {
            return request;
        }
    }


