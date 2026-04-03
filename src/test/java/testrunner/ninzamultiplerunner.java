package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
	import io.cucumber.testng.CucumberOptions;

	@CucumberOptions(
	    features = "src/test/java/feature/nizadatatablefrmultiple.feature",        
	    glue = "stepDefinition",                   
	    plugin = {
	        "pretty",                              
	        "html:target/cucumber-reports-Ninzamultiple.html",   
	                  
	    },
	    monochrome = true                        
//	    dryRun = false                             
	)
	public class ninzamultiplerunner   extends AbstractTestNGCucumberTests {
	}



