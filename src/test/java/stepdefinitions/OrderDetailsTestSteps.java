package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.rest.SerenityRest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OrderDetailsTestSteps {


    String baseURI;
    RequestSpecification request;
    Logger logger = LogManager.getLogger(OrderDetailsTestSteps.class.getName());
    Response response;

    @Given("Order Details Get Api with required request headers")
    public void orderDetailsGetApiWithRequiredRequestHeaders() {
        System.out.println("Given =>orderDetailsGetApiWithRequiredRequestHeaders");
        baseURI = "https://api.qaautomationlabs.com/v1/orders/1"; //CacheUtils.cache.get(NEAutomationConstants.baseURIEnvironment);
        RestAssured.baseURI = baseURI;
        request = SerenityRest.given()
                .header("Accept", "application/json");

    }

    @When("I Hit Order Details Get API for {string}")
    public void iHitOrderDetailsGetApiFor(String arg0) {
        System.out.println("When=>iHitOrderDetailsGetApiFor");

         response=request.get(baseURI);
//        String resJson = response.asString();
        String prettyPrint = response.prettyPrint();
//
//        System.out.println("resJson=>"+resJson);
//        System.out.println("prettyPrint=>"+prettyPrint);
    }

    @Then("Validate Order Details API response StatusCode is {string}")
    public void validateOrderDetailsApiResponseStatuscodeIs(String arg0) {
        System.out.println("Then=>validateOrderDetailsApiResponseStatuscodeIs");
        int eStatusCode = response.getStatusCode();
        System.out.println("getStatusCode=>"+eStatusCode);

    }

    @Then("Validate in response body the status is {string}")
    public void validateInResponseBodyTheStatusIs(String arg0) {
        System.out.println("Then =>validateInResponseBodyTheStatusIs"+arg0);
        //throw new io.cucumber.java.PendingException();
    }
}
