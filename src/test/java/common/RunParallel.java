package common;

import org.testng.annotations.Test;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(publish = true, features = {
		 "src/test/resources/feature",
//		 "src/test/resources/BlazeDemoFindFlight.fearture",
}
		, glue = { "common", "stepsDefinition" }
//		, tags = " @TestBlazeDemo "
		// , dryRun = true
		, plugin = { "pretty",
				"summary",
				"junit:target/cucumber.xml",
				"html:target/cucumber/index.html",
				"json:target/cucumber.json",
		}, monochrome = true)

@Test
public class RunParallel extends AbstractTestNGCucumberTests {

}

