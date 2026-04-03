package testrunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/feature/ninza.feature",
glue="stepDefinition",
plugin= {
		"pretty",
		"html:target/ninza.html"
		},
monochrome=true)

public class 	Ninzarunner extends AbstractTestNGCucumberTests {
	

}
