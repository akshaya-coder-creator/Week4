package testrunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
public class fakerestrunner {
		@CucumberOptions(features="src/test/java/feature/fakerest.feature",
		glue="stepDefinition",
		plugin= {
				"pretty",
				"html:target/fakerest.html"
				},
		monochrome=true)

		public class TestRunner extends AbstractTestNGCucumberTests {
			

		}

	}


