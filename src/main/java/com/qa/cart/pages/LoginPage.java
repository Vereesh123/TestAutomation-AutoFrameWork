package com.qa.cart.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.cart.utils.AppConstants;
import com.qa.cart.utils.ElementUtils;

public class LoginPage {
	
	private WebDriver driver;
	private ElementUtils elUtils;
	private static final Logger log = LogManager.getLogger(LoginPage.class);
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		elUtils= new ElementUtils(driver);
		}
	
	private final By email = By.xpath("//input[@id='input-email']");
	private final By pass = By.xpath("//input[@id='input-password']");
	private final By loginBtn = By.xpath("//input[@value='Login']");
	private final By forgotPwd =By.xpath("(//a[text()='Forgotten Password'])[1]");
	private final By mainHeader =By.xpath("//h2[text()='New Customer']");
	private final By register = By.xpath("(//a[text()='Register'])[2]");
	
	
	private final By waringMessage = By.xpath("//div[@class='alert alert-danger alert-dismissible']");
	public String getPageTitle() {
	 String pageTitle=elUtils.waitForTitleExact(AppConstants.LOGIN_PAGE_TITLE,AppConstants.DEFAUTL_SHORT_WAIT);
	// System.out.println("Login Page Title is:" +pageTitle);
	 log.info("Login Page Title is:\" +pageTitle");
	 ChainTestListener.log("Application Page Title Is:" +pageTitle);
	 return pageTitle;
	}
	
	public String getPageUrl() {
		String pageUrl=elUtils.waitForURLContains(AppConstants.LOGIN_PAGE_FRACTION_URL, AppConstants.DEFAULT_MEDIUM_WAIT);
		//System.out.println("Login Page Url Contains:" +pageUrl);
		log.info("Login Page Url Contains:\" +pageUrl");
		ChainTestListener.log("Application Page URL:" +pageUrl);
		return pageUrl;
	}
	
	public boolean checkForgorPwdLinkExist() {
		boolean flag=elUtils.isElementDisplayed(forgotPwd);
		return flag;
	}
	public boolean checkHederTextisExist() {
		boolean flag=elUtils.isElementDisplayed(mainHeader);
		return flag;
	}
	
	public AccountPage doLogin(String username, String password) {
		elUtils.waitForElementPresence(email, AppConstants.DEFAUTL_SHORT_WAIT).sendKeys(username);
		elUtils.waitForElementVisibility(pass, AppConstants.DEFAUTL_SHORT_WAIT).sendKeys(password);
		elUtils.doClick(loginBtn);
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return new AccountPage(driver);
	}
	
	public RegisterPage clickRegister() {
		elUtils.doClick(register);
		
		return new RegisterPage(driver);
	}
	
	public boolean doLoginWithInvalidCreds(String invalidUname, String invalidPassWd) {
		WebElement el=elUtils.waitForElementPresence(email, AppConstants.DEFAUTL_SHORT_WAIT);
		el.clear();
		el.sendKeys(invalidUname);
		WebElement el2=elUtils.waitForElementPresence(pass, AppConstants.DEFAUTL_SHORT_WAIT);
		el2.clear();
		el2.sendKeys(invalidPassWd);
		elUtils.doClick(loginBtn);
		
		
		String warningMsgText=elUtils.waitForElementPresence(waringMessage, AppConstants.DEFAUTL_SHORT_WAIT).getText();
		System.out.println("Warning Message For Invaid Credentials:" +warningMsgText);
		
	if(warningMsgText.contains(AppConstants.LOGIN_INCORRECT_CREDENTIAL_EXAUST_MESSAGE)) {
		return true;
	}
	else if(warningMsgText.contains(AppConstants.LOGIN_INCORRECT_CREDENTIALS_MESSAGE)) {
		return true;
	}
	else {
		return false;
	}
	
	}
	

}
