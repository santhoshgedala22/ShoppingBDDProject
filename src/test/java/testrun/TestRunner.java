package testrun;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(

		features = { "./Features/AddtoCart.feature" },
		glue = {"stepdef" }, 
		dryRun = false, 
		monochrome = true,  
		plugin = { "pretty","html:target/Reports/TestReport/sample-report.html" }

)

public class TestRunner {

}
