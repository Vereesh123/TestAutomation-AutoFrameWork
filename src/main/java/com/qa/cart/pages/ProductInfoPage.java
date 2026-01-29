package com.qa.cart.pages;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.cart.utils.AppConstants;
import com.qa.cart.utils.ElementUtils;

public class ProductInfoPage {
	
	private WebDriver driver;
	private ElementUtils elUtils;
	
	public ProductInfoPage(WebDriver driver) {
		this.driver= driver;
		elUtils= new ElementUtils(driver);
	}
	
	public Map<String, String>productInfo;
	
	private final By header = By.tagName("h1");
	private final By imagesCount = By.xpath("//a[@class='thumbnail']");
	
	private final By productMetaData = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[1]/li");
	private final By productPrice = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[2]/li");
	
	public int productImagesCount() {
		int totalImages=elUtils.getTotalElementsCount(imagesCount);
		return totalImages;
	}
	
	public String productHeader() {
		String prodText=elUtils.waitForElementVisibility(header, AppConstants.DEFAUTL_SHORT_WAIT).getText();
		System.out.println("Product Header Name is:" +prodText);
		return prodText;
		
	}
	
	public void getProductMetaData() {
		List<WebElement>productMeaList=elUtils.waitForMultiplePrsenceOfElements(productMetaData, AppConstants.DEFAUTL_SHORT_WAIT);
		System.out.println("Product Meta Data List:"+productMeaList.size());
		
		for(WebElement e:productMeaList) {
			String text = e.getText();
			
//			Brand: Apple
//			Product Code: Product 17
//			Reward Points: 700
//			Availability: Out Of Stock
			String meta[]= text.split(":");
			String key = meta[0];
			String value = meta[1].trim();
			
			productInfo.put(key, value);
		}
	}
	
	public void getProductPriceData() {
	  List<WebElement>priceList=elUtils.waitForMultiplePrsenceOfElements(productPrice, AppConstants.DEFAUTL_SHORT_WAIT);
	  System.out.println("Price List Is:" +priceList.size());
	  //Ex Tax: $1,000.00
	 String productPrice= priceList.get(0).getText();
	 String exTaxPrice=priceList.get(1).getText().split(":")[1].trim();
	 
	 productInfo.put("Product Price", productPrice);
	 productInfo.put("Exclusive Tax Price", exTaxPrice);
	 
	}
	
	public Map<String, String> getProductInfo() {
	 productInfo = new HashMap<String, String>();
	 getProductMetaData();
	 getProductPriceData();
	 System.out.println("Product Info is:\n" +productInfo);
	 return productInfo;
	}

}
