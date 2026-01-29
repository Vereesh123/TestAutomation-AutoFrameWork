package com.qa.cart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.cart.base.BaseTest;

public class SearchResultsPageTest extends BaseTest {
	
	@BeforeClass
	public void searchSetUp() {
	  accPage=loginPage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
	}
	
	@Test
	public void headersExistTest() {
		boolean flag=searchPage.searchPageHeaderExist();
		Assert.assertTrue(flag);
	}

	
	@Test
	public void doselectProductTest() {
		  searchPage= accPage.doSearch("macbook");
		 productPage= searchPage.doSelect("MacBook Air");
		 int proCount=productPage.productImagesCount();
		 Assert.assertEquals(proCount, 4);
		  
	}

}
