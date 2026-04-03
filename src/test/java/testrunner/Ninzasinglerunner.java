package testrunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
	import io.cucumber.testng.CucumberOptions;

	@CucumberOptions(
	    features = "src/test/java/feature/nizadatatablefrsingle.feature",        
	    glue = "stepDefinition",                   
	    plugin = {
	        "pretty",                              
	        "html:target/cucumber-reports-NinzaSingle.html",   
	                  
	    },
	    monochrome = true                        
//	    dryRun = false                             
	)
	public class Ninzasinglerunner   extends AbstractTestNGCucumberTests {
	}

