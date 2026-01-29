package com.qa.cart.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.cart.utils.AppConstants;
import com.qa.cart.utils.ElementUtils;

public class RegisterPage {
	
	private WebDriver driver;
	private ElementUtils elUtils;
	
	public RegisterPage(WebDriver driver) {
		this.driver= driver;
		elUtils= new ElementUtils(driver);
		
	}
	
	private final By firstname=By.xpath("//input[@name='firstname']");
	private final By lastname = By.xpath("//input[@name='lastname']");
	private final By email = By.xpath("//input[@name='email']");
	private final By phone= By.xpath("//input[@name='telephone']");
	private final By password = By.xpath("//input[@name='password']");
	private final By confirmPassword = By.xpath("//input[@name='confirm']");
	private final By subscribeYes = By.xpath("(//label[@class='radio-inline']/input[@name='newsletter'])[1]");
	private final By subscribeNo = By.xpath("(//label[@class='radio-inline']/input[@name='newsletter'])[2]");
	private final By agree = By.xpath("//input[@name='agree']");
	private final By continueBtn= By.xpath("//input[@value='Continue']");
			
	private final By logOutLink = By.xpath("(//a[text()='Logout'])[2]");
	private final By registerLink = By.xpath("(//a[text()='Register'])[2]");
	
	private final By successMessg= By.cssSelector("div#content h1");
	
	public boolean doRegister(String firstName, String lastName, String mail, String telePhone, String passWd, String sub) {{
		
		elUtils.waitForElementPresence(firstname, AppConstants.DEFAUTL_SHORT_WAIT).sendKeys(firstName);
		elUtils.doSendKeys(lastname, lastName);
		elUtils.doSendKeys(email, mail);
		elUtils.doSendKeys(phone, telePhone);
		elUtils.doSendKeys(password, passWd);
		elUtils.doSendKeys(confirmPassword, passWd);
		if(sub.equalsIgnoreCase("yes")) {
			elUtils.doClick(subscribeYes);
		}
		else {
			elUtils.doClick(subscribeNo);
		}
		elUtils.doClick(agree);
		elUtils.doClick(continueBtn);
		
		  String succMsgText=elUtils.waitForElementPresence(successMessg, AppConstants.DEFAUTL_SHORT_WAIT).getText();
		  System.out.println("Success Message Is:" +succMsgText);
		  
		  elUtils.doClick(logOutLink);
		  elUtils.doClick(registerLink);
		  
		  if(succMsgText.equals(AppConstants.USER_REGISTER_SUCCESS_MESSAGE)) {
			  return true;
		  }
		  else {
			  return false;
		  }
	}
		
	}
}
