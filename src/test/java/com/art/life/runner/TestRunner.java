package com.art.life.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features= {"src\\test\\resources\\features"},
		glue= {"com.art.life.steps","com.art.life.hooks"},
		publish=true,
		plugin= {"pretty","html:target/cucumber-reports/TestRunner.html"}
		
		)





public class TestRunner extends AbstractTestNGCucumberTests {
	
	

}
