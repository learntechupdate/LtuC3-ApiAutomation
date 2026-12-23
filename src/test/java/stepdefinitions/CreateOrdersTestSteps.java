package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Assert;

import java.net.URI;

public class CreateOrdersTestSteps {

     String baseURI;
     RequestSpecification request;
     Response response;
    private String payload;
    private URI URL;

    @Given("Create Bulk Orders POST API with required request headers withApikey and endpoint")
    public void createBulkOrdersPostApiWithRequiredRequest() {

        System.out.println("\nGiven =>orderDetailsGetApiWithRequiredRequestHeaders");
        baseURI = "https://api.qaautomationlabs.com/v1/orders/bulk"; //CacheUtils.cache.get(NEAutomationConstants.baseURIEnvironment);
        RestAssured.baseURI = baseURI;
        request = SerenityRest.given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/json");
    }

    @When("I Hit Create Bulk Orders POST API with Payload")
    public void iHitCreateBulkOrdersPostApiWith() {
        payload="{\n" +
                "  \"items\": [\n" +
                "    {\n" +
                "      \"customerId\": 7,\n" +
                "      \"items\": [\n" +
                "        {\n" +
                "          \"productId\": 3,\n" +
                "          \"quantity\": 2\n" +
                "        }\n" +
                "      ],\n" +
                "      \"currency\": \"USD\"\n" +
                "    },\n" +
                "    {\n" +
                "      \"customerId\": 7,\n" +
                "      \"items\": [\n" +
                "        {\n" +
                "          \"productId\": 3,\n" +
                "          \"quantity\": 2\n" +
                "        }\n" +
                "      ],\n" +
                "      \"currency\": \"USD\"\n" +
                "    }\n" +
                "  ]\n" +
                "}";
        response = request.body(payload).post(baseURI);
        System.out.println("response--------\n" + response.asString());

    }

    @Then("Validate in Response body Create Bulk Orders  POST API for StatusCode {string} count is {string}")
    public void validateInResponseBodyCreateBulkOrdersPost(String eStatusCode, String eCount) {

        String aStatusCode = String.valueOf(response.getStatusCode());
        String prettyPrint = response.prettyPrint();
        String aCount = response.jsonPath().getString("count");
        System.out.println("\nActual aCount of Order :  " +aCount);
        Assert statusAssert = null;
        statusAssert.assertEquals(eCount,aCount);

    }
}
