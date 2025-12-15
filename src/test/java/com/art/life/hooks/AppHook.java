package com.art.life.hooks;





import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.art.life.factory.DriverFactory;


import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;


public class AppHook {
	public static WebDriver driver;
	public static Logger   logger ;
	
	@BeforeAll()
	public static void lauchBrowser() {
		DriverFactory df=new DriverFactory();
		df.initBrowser("chrome");
		DriverFactory.driver.manage().window().maximize();
		logger = LogManager.getLogger(AppHook.class);
		
     logger.info("invoking the browser");
		
		
	}
	
	
	

	@After()
	public void tearDown(Scenario scenario) {
		if(scenario.isFailed()) {
			
			String scName=scenario.getName().replaceAll(" ","_");
			TakesScreenshot ts=(TakesScreenshot) DriverFactory.getDriver();
			byte[] source=ts.getScreenshotAs(OutputType.BYTES);
			scenario.attach(source, "image/png", scName);
		}
	}
	
	
	@AfterAll()
	public static void closingBrowser() {
		DriverFactory.driver.quit();
		logger.info("Quit the browser");

	}
	

}
