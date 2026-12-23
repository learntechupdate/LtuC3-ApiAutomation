package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.rest.SerenityRest;

public class CreateOrderV2TestSteps {

     String baseURI;
     RequestSpecification request;
     String endPoint;
    private String payload;

    @Given("Create Bulk Orders POST API with required request headers and endpoint")
    public void createBulkOrdersPostApiWithRequiredRequest() {

        baseURI = "https://api.qaautomationlabs.com";//CacheUtils.cache.get(NEAutomationConstants.baseURIEnvironment);
        RestAssured.baseURI = baseURI;

       /* request = apiKeyInput.equalsIgnoreCase("x-api-key") ?
                SerenityRest.given().header("Content-Type", "application/json")
                : SerenityRest.given().header("Content-Type", "application/json")
                .header("x-api-key", apiKeyInput);*/

         request = SerenityRest.given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/json");

        /*endPoint = activationOrSimType.equals("psim") ?
                configurationReader.getEndPointVzwActivateSubscriberPsim()
                : configurationReader.getEndPointVzwActivateSubscriberEsim();
        logger.info("endPoint: " + endPoint);*/

        endPoint="/v1/orders/bulk";

    }

    @When("I Hit Create Bulk Orders POST API with jsonPayload {string} file name")
    public void iHitCreateBulkOrdersPostApiWith(String jsonPayloadinputFilename) {

        String URL = baseURI + endPoint;

        /*logger.info("URL -------------------\n" + URL);

        logger.info("testJsonFileName : " + fileNameInput);
        payload = activateSubscriberPayload.activateGetRequestPayloadFromJsonFileWithoutUpdate(activationOrSimType, fileNameInput);

        logger.info("payload--------\n" + payload);

        response = request.body(payload).post(URL);
        logger.info("response--------\n" + response.asString());*/


        payload


    }

    @Then("Validate in Response body Create Bulk Orders  POST API for StatusCode {string}")
    public void validateInResponseBodyCreateBulkOrdersPost(String arg0) {
    }

    @Then("Validate count is {string} and currency is {string}")
    public void validateCountIsAndCurrencyIs(String arg0, String arg1) {

    }
}
