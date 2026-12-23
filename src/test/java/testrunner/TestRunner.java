package testrunner;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * TestRunner class
 *
 * @author LTU
 * @since 1.1.1
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        plugin = {"pretty"},
        features = {

                ////****LTU Regression*****
//                "src/test/java/features/01TestEnvironmentSetUp.feature",
//                "src/test/java/features/GetOrderDetails.feature",
//                "src/test/java/features/CreateOrders.feature"

        },
        glue = "stepdefinitions"
)
public class TestRunner {

}
