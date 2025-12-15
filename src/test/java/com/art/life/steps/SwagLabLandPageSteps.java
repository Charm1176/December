package com.art.life.steps;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.art.life.factory.DriverFactory;

import com.art.life.pages.SwagLabLandingPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SwagLabLandPageSteps  {
	
	public WebDriver driver;
	
	 SwagLabLandingPage slp=new SwagLabLandingPage(DriverFactory.getDriver());
	 public static Logger   logger= LogManager.getLogger(SwagLabLandingPage.class);


		
	
	
	@Given("user at swaglab landing page")
	public void user_at_swaglab_landing_page() {
		System.out.println("user is at landingPage");
	  
	}

	@Then("verify user at swaglabpage by verifying logo")
	public void verify_user_at_swaglabpage_by_verifying_logo() {
		
	     boolean result=slp.isLogoDispalyed();
	     Assert.assertEquals(result, true);
	     logger.info("verified loggo");
	}

	@When("added the saucebackpack to cart")
	public void added_the_saucebackpack_to_cart() {
        slp.addBackPack();
        logger.info("Back pack added to cart");
	}

	@When("added the sauceboltTShirt to cart")
	public void added_the_saucebolt_t_shirt_to_cart() {
	    slp.addTshirt();
	    logger.info("Tshirt added to cart");
	}

	@When("clicking ont the cartcontainer")
	public void clicking_ont_the_cartcontainer() {
	       slp.clickOnCartContainer();
	       logger.info("clicked on cartcontainer");

	}

	@When("Clicking the checkout")
	public void clicking_the_checkout() {
	   slp.clickOnCheckout();
	   logger.info("clicked on checkout");

	}

	@Then("user should at the checkout page")
	public void user_should_at_the_checkout_page() {
	 boolean result=  slp.isCheckOutInfo();
	 Assert.assertEquals(result,true);
	 logger.info("verified checkout page");

	}

	@Given("user is at the checkout page")
	public void user_is_at_the_checkout_page() {
		System.out.println("user is at th checkoutpage");
	   
	}

	@When("entering the firstname {string}")
	public void entering_the_firstname(String fname) {
	  slp.enterFirstname(fname);
	  logger.info("entered checkout fname is "+fname);
	}

	@When("entering the lastname {string}")
	public void entering_the_lastname(String lname) {
	 slp.enterLastname(lname);
	 logger.info("entered checkout lname is "+lname);
	}
	@When("entering the postalcode {string}")
	public void entering_the_postalcode(String pcode) {
	slp.enterPostalcode(pcode);
	logger.info("entered checkout postalcode is "+pcode);
	}

	@When("clicking the continue button")
	public void clicking_the_continue_button() {
	   slp.clickContinue();
	}

	@Given("user at the checkout overview page")
	public void user_at_the_checkout_overview_page() {
	System.out.println("user is at the overview page");
	}

	@Then("Verifying the totalsum  {float}")
	public void verifying_the_totalsum(Float expect) {
	   String value=slp.getTextLabel();
	   System.out.println(value);
	   Assert.assertEquals(Float.parseFloat(value),expect);
	   logger.info("verified total sum");
	}

	@When("clicking on the finish button")
	public void clicking_on_the_finish_button() {
	slp.clickOnFinish();
	logger.info("clicked on finish");
	}



}
