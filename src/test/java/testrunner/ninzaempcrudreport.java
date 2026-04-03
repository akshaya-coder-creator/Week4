package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/feature/ninzaempcrud.feature",
    glue = "stepDefinition",
    plugin = {"pretty", "html:target/ninza_so-report.html"},
    monochrome = true
)
public class ninzaempcrudreport extends AbstractTestNGCucumberTests {
}