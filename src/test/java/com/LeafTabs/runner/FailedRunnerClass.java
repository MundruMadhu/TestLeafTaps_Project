package com.LeafTabs.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
(
	features="@target/rerun.txt",
	glue={"com.LeafTabs.Hooks","com.LeafTabs.stepDefinitions"},
	plugin={"pretty","html:target/report.html"}		
)

public class FailedRunnerClass extends AbstractTestNGCucumberTests {

}
