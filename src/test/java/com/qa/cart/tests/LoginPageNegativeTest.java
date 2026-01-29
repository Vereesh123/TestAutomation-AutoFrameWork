package com.qa.cart.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.cart.base.BaseTest;

public class LoginPageNegativeTest extends BaseTest {
	

	@DataProvider
	public Object[][] getNegativeLoginData() {
		return new Object[][] {
			{"","test"}, {"test@gmail.com", ""},{"", ""} //3.Failures: a. first clear the first data.
		};
	}
	
	@Test(dataProvider = "getNegativeLoginData")
	public void negativeLoginTest(String uname, String pass) {
		boolean flag=loginPage.doLoginWithInvalidCreds(uname, pass);
		Assert.assertTrue(flag);
	}

	 
}
