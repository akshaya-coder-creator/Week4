package testrunner;
	import io.cucumber.testng.AbstractTestNGCucumberTests;
	import io.cucumber.testng.CucumberOptions;

		@CucumberOptions(features="src/test/java/feature/github.feature",
		glue="stepDefinition",
		plugin= {
				"pretty",
				"html:target/github.html"
				},
		monochrome=true)

		public class Githubrunner extends AbstractTestNGCucumberTests {
			

		}




