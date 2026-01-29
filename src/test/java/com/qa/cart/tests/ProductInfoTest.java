package com.qa.cart.tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.qa.cart.base.BaseTest;

public class ProductInfoTest extends BaseTest {
	
	@BeforeClass
	public void prodSetUp() {
		accPage=loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}
	
	
	@DataProvider
	public Object[][] productData() {
		Object obj[][]= {{"macbook", "MacBook Air"},
				{"samsung","Samsung SyncMaster 941BW"},
				{"canon","Canon EOS 5D"}};
		return obj;
	}
	
	@Test(dataProvider = "productData")
	public void productHeaderTest(String searcPName,String productName) {
		     searchPage=accPage.doSearch(searcPName);
		      productPage=searchPage.doSelect(productName);
		   String prNameHeader =productPage.productHeader();
		    Assert.assertEquals(prNameHeader, productName);
		
		
	}
	
	@DataProvider
	public Object[][] productImagesData() {
		Object obj[][]= {{"macbook","MacBook Air",4},
				{"samsung","Samsung SyncMaster 941BW",1},
				{"canon","Canon EOS 5D",3}};
		return obj;
		}
	
	
	@Test(dataProvider = "productImagesData")
	public void productImagesCount(String searchPname, String selectPName, int number) {
		searchPage=accPage.doSearch(searchPname);
	      productPage=searchPage.doSelect(selectPName);
	        int imagesCount=productPage.productImagesCount();
	        Assert.assertEquals(imagesCount, number);
		
	}
	
	@Test
	public void productInfoTest() {
		searchPage= accPage.doSearch("macbook");
		productPage=searchPage.doSelect("MacBook Pro");
		Map<String, String>allProductInfo=productPage.getProductInfo();
		SoftAssert so = new SoftAssert();
		
		so.assertEquals(allProductInfo.get("Brand"), "Apple");
		so.assertEquals(allProductInfo.get("Product Code"), "Product 18");
		so.assertEquals(allProductInfo.get("Availability"),"Out Of Stock7");
		so.assertEquals(allProductInfo.get("Reward Points"), "800");
		so.assertEquals(allProductInfo.get("Product Price"), "$2,000.00");
		so.assertAll();
	}
	
	

}
