package com.qa.cart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.cart.utils.ElementUtils;

public class SearchResultsPage {
	
	private WebDriver driver;
	private ElementUtils elUtils;
	
	public SearchResultsPage(WebDriver driver) {
		this.driver = driver;
		elUtils= new ElementUtils(driver);
	}
	
	
	private By searchResultsHeader = By.tagName("h2");
	private By productsCount = By.xpath("//div[@class='product-thumb']");
	
	
	public boolean searchPageHeaderExist() {
		boolean flag=elUtils.isElementDisplayed(searchResultsHeader);
		return flag;
	}
	
	public int searchResultProductCount() {
	  int productResutlsCount= elUtils.getTotalElementsCount(productsCount);
	  return productResutlsCount;
	}
	
	public ProductInfoPage doSelect(String productName) {
		System.out.println("Selected ProductName is:" +productName);
		elUtils.doClick(By.linkText(productName));
		
		return new ProductInfoPage(driver);
	}

}
