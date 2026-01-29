package com.qa.cart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.cart.base.BaseTest;

public class AccountPageTest extends BaseTest {
	
	@BeforeClass
	public void accSetUp() {
	  accPage=loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}
	
	
	@Test
	public void accountPageHeadersCountTest() {
		int headerCount=accPage.headersTextCount();
		Assert.assertEquals(headerCount, 4);
	}
	
	@Test 
	public void accountPageLogOutTest() {
		boolean flag=accPage.logOutBtnCheck();
		Assert.assertTrue(flag);
	}
	
	@Test
	public void doSendKeysTest() {
		accPage.doSearch("macbook");
	}
	
	

}
