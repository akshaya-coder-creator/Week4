package testrunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

		@CucumberOptions(
		    features = "src/test/java/feature/ninzapojo.feature",
		    glue = "stepDefinition",
		    plugin = {"pretty", "html:target/ninzapojo-report.html"},
		    monochrome = true
		)

		public class ninzacucumberfrompojo extends AbstractTestNGCucumberTests {
		}



