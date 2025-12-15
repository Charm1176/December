package com.art.life.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.art.life.utility.ReadProperty;

public class DriverFactory {
	public static WebDriver driver;
	
	public  WebDriver initBrowser(String browserName)  {
		
		try   {
		if(browserName.equals(ReadProperty.readProperty("browser"))) {
			driver=new ChromeDriver();	
		}
		else {
			driver=new FirefoxDriver();
		}      }
		
		catch (Exception e) {
			throw new RuntimeException("please check config file");
		}
		return driver;
		}
	
	
 public static WebDriver getDriver( ) {
	 return driver;
 }
}
