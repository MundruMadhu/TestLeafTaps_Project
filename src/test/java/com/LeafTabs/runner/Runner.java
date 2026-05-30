package com.LeafTabs.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
	
	@CucumberOptions
	(
	   features="src/test/resources/features/LeafTapsLoginPage.feature",
	   glue={"com.LeafTabs.Hooks","com.LeafTabs.stepDefinitions"},
	   plugin= {"pretty","html:target/report.html","rerun:target/rerun.txt"},
	   monochrome=true,
	   dryRun=false	
    )
	
	public class Runner extends AbstractTestNGCucumberTests
	{
	
    }
