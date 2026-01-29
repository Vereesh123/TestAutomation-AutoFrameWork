package com.qa.cart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.cart.utils.AppConstants;
import com.qa.cart.utils.ElementUtils;

public class AccountPage {
	
	private WebDriver driver;
	private ElementUtils elUtils;
	
	public AccountPage(WebDriver driver) {
		this.driver = driver;
		elUtils = new ElementUtils(driver);
	}
	private By mainHeadersExist = By.tagName("h2");
	private By checkForLogOut = By.xpath("(//a[text()='Logout'])[2]");
	private By searchBar = By.xpath("//input[@name='search']");
	private By searchIcon = By.xpath("//div[@id='search']//button");
	
	public int headersTextCount() {
	  int elementCount= elUtils.getTotalElementsCount(mainHeadersExist);
	  return elementCount;
	}
	
	public boolean logOutBtnCheck() {
		boolean flag=elUtils.isElementDisplayed(checkForLogOut);
		return flag;
	}
	
	public SearchResultsPage doSearch(String searchValue) {
		System.out.println("Searched Item Is:" +searchValue);
		
		WebElement el=elUtils.waitForElementPresence(searchBar, AppConstants.DEFAUTL_SHORT_WAIT);
		el.clear();
		el.sendKeys(searchValue);
		elUtils.doClick(searchIcon);
		
		return new SearchResultsPage(driver);
		
		
		
	}
	
	

}
