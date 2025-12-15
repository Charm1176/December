package com.art.life.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.art.life.factory.DriverFactory;



public class SwagLoginPage {
	WebDriver driver;
	
	@FindBy(xpath="//input[@id='user-name']")
	private WebElement userName;
	
	@FindBy(xpath="//input[@id='password']")
	private WebElement passWord;
	
	
	@FindBy(xpath="//input[@id='login-button']")
	private WebElement loginButton;
	
	
	
	public SwagLoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	public void enterUsername(String username) {
		DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		userName.sendKeys(username);
	}
	
	public void enterPassword(String password) {
		DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		passWord.sendKeys(password);
	}
	
	public void clickingLogin() {
		DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		loginButton.click();
		DriverFactory.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	
	

}
