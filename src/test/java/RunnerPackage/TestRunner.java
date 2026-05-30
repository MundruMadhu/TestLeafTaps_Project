package RunnerPackage;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
	(
	    features = "src/test/resources/features/Register.feature",
		glue={"stepDefinitions","hooks"},
		plugin= {"pretty","html:targets/Register.html"},
		monochrome=true,
	    dryRun=true		
	)

	public class TestRunner extends AbstractTestNGCucumberTests 
	{
		
	}


