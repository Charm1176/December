package com.art.life.steps;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.art.life.factory.DriverFactory;

import com.art.life.pages.SwagLoginPage;
import com.art.life.utility.ReadProperty;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginSteps  {
	
	
	
	public static Logger   logger = LogManager.getLogger(LoginSteps.class);
	
	 SwagLoginPage swg=new SwagLoginPage(DriverFactory.getDriver());

	@Given("user at the loginpage")
	public void user_at_the_loginpage()   {
		
		 try {
		DriverFactory.driver.get(ReadProperty.readProperty("url"));
		}
		 
		 catch(Exception e) {
			 throw new RuntimeException("please check DriverFactory method");
		 }
		DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		logger.info("url opened");
	}

	@When("entering the username {string}")
	public void entering_the_username(String password) {
		logger.info("usernane is entering");
		swg.enterUsername(password);
		logger.info("usernane is entered"+password);
	   
	}

	@When("entering the password {string}")
	public void entering_the_password(String password) {
		logger.info("password is entering");
		
		swg.enterPassword(password);
		logger.info("usernane is entered"+password);
	}

	@When("cick on the loginbutton")
	public void cick_on_the_loginbutton() {
		swg.clickingLogin();
		logger.info("login button clicked");
	    
	}

}
