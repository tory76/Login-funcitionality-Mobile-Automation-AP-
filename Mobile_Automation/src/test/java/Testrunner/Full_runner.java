package Testrunner;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features ="src/test/resources/Features",glue = "Step_definitions",
        tags = "@login",
        plugin ={"pretty", "html:Report/Report1.html"},
        monochrome = true)
public class Full_runner {
}
