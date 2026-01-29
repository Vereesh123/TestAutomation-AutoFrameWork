package com.qa.cart.base;

import java.io.File;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.cart.factory.DriverFactory;
import com.qa.cart.listeners.TestAllureListener;
import com.qa.cart.pages.AccountPage;
import com.qa.cart.pages.LoginPage;
import com.qa.cart.pages.ProductInfoPage;
import com.qa.cart.pages.RegisterPage;
import com.qa.cart.pages.SearchResultsPage;

import io.qameta.allure.internal.shadowed.jackson.databind.annotation.JsonAppend.Prop;
//@Listeners({ChainTestListener.class, TestAllureListener.class})
public class BaseTest {
	
	
	
	public WebDriver driver;
	public DriverFactory df;
	public LoginPage loginPage;
	public AccountPage accPage;
	public SearchResultsPage searchPage;
	public ProductInfoPage productPage;
	public Properties prop;
	public RegisterPage registrationPage;
	
	@Parameters({"browser"})
	@BeforeTest
	public void setUp(@Optional("chrome") String browserName) {
		df= new DriverFactory();
		prop=df.initProp();
		if(browserName!=null) {
			prop.setProperty("browser", browserName);
		}
	   driver=df.initDriver(prop);
		loginPage = new LoginPage(driver);
		
	}
	@AfterMethod
	public void getScreeenShotAsFile(ITestResult result) {
		if(!result.isSuccess()) {
			ChainTestListener.embed(DriverFactory.addScreenShotAsFile(), "imag/png");
		}
		
	}
	
	@AfterTest
	public void tearDown() {
		driver.close();
	}
	

}
