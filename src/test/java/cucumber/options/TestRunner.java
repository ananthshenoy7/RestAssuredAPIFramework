package cucumber.options;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/java/features",
    glue = {"stepDefinations"},
    plugin = {"pretty",
            "json:target/cucumber.json",
            "html:target/cucumber-html-report"}
   // tags = "@AddPlace"
)
public class TestRunner {

	    @AfterClass
	    public static void writeReport() {
	        ReportRunner.generateReport();
	    }
	}
	




