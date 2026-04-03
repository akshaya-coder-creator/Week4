package testrunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
public class CucumberTestRunner {
	@CucumberOptions(features="src/test/java/feature/CRUD.feature",
	glue="stepDefinition",
	plugin= {
			"pretty",
			"html:target/cucumber1.html"
			},
	monochrome=true)

	public class TestRunner extends AbstractTestNGCucumberTests {
		

	}

}
