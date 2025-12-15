package com.art.life.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.art.life.factory.DriverFactory;

public class SwagLabLandingPage {
  WebDriver driver;
  
     @FindBy(xpath="//div[@class='app_logo']")
      private WebElement logo;
     
     @FindBy(xpath="//button[@id='add-to-cart-sauce-labs-backpack']")
     private WebElement sauceLabsBackPackAddcart;
     
     
     @FindBy(xpath="//button[@id='add-to-cart-sauce-labs-bolt-t-shirt']")
     private WebElement sauceLabsBoldTShirtAddcart;
 
     @FindBy(xpath="//div[@id='shopping_cart_container']/child::a")
     private WebElement cartContainer;
     
     
     @FindBy(xpath="//button[@id='checkout']")
     private WebElement checkout;
     
     
     @FindBy(xpath="//span[text()='Checkout: Your Information']")
     private WebElement checkoutInfoElement;
     
     
     
     @FindBy(xpath="//input[@id='first-name']")
     private WebElement firstname;
     
     @FindBy(xpath="//input[@id='last-name']")
     private WebElement lastname;
     
     
     @FindBy(xpath="//input[@id='postal-code']")
     private WebElement postalCode;
     
     
     @FindBy(xpath="//input[@id='continue']")
     private WebElement continueOp;
     
     
     @FindBy(xpath="//div[text()='49.66']")
     private WebElement totalLabel;
     
     @FindBy(xpath="//button[@id='finish']")
     private WebElement finishButton;
     
     
     public   SwagLabLandingPage(WebDriver driver) {
    	 this.driver=driver;
    	 PageFactory.initElements(driver, this);
    	 
     }
     
     
     public boolean isLogoDispalyed() {
    	 DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 return logo.isDisplayed();
     }
     
     public void addBackPack() {
    	 DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 sauceLabsBackPackAddcart.click();
     }
     
     public void addTshirt() {
    	 DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 sauceLabsBoldTShirtAddcart.click();
     }
     
     
     public void clickOnCheckout() {
    	 DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 checkout.click();
    	 DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	
     }
     
     public boolean isCheckOutInfo() {
    	 DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 return checkoutInfoElement.isDisplayed();
     }
     
     public void enterFirstname(String fname) {
    	 DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 firstname.sendKeys(fname);
     }
     
     public void enterLastname(String lname) {
    	 DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 lastname.sendKeys(lname);
     }
     
     public void enterPostalcode(String val ) {
    	 DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 postalCode.sendKeys(val);
     }
     
    public void clickContinue() {
    	DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	continueOp.click();
    	
    }
    
    
    public String getTextLabel() {
    	String total= totalLabel.getText();
         String value=   total.replaceAll("[^0-9.]", "");
         System.out.println(value);
         return value;
    }
    
    
    public void clickOnFinish() {
    	DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	finishButton.click();
    }
    
    
    public void clickOnCartContainer() {
    	DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	cartContainer.click();
    }


}
     
