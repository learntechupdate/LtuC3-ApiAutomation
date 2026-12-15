package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class TestEnvironmentSetUp {


    @Given("^Test Environment details in config file$")
    public void test_environment_details_in_config_file() {

    }

    @Then("save the environment details for further execution")
    public void saveTheEnvironmentDetailsForFurtherExecution() {
        throw new io.cucumber.java.PendingException();
    }


   }
