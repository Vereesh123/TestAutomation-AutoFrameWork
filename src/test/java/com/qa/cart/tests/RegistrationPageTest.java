package com.qa.cart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.cart.base.BaseTest;
import com.qa.cart.pages.LoginPage;
import com.qa.cart.utils.ExcelUtils;

import io.opentelemetry.api.internal.StringUtils;

public class RegistrationPageTest extends BaseTest {
	
	
	@BeforeTest
	public void registerSetUp() {
		registrationPage=loginPage.clickRegister();
	}
	
	@DataProvider
	public Object[][] getDataFromSheet() {
		Object obj[][]= ExcelUtils.getData("registration_sheet");
		return obj;
	}
	
	@Test(dataProvider = "getDataFromSheet")
	public void registerTest(String fname, String lname, String phoneNumber,String passWord, String subYesNo) {
	boolean flag=registrationPage.doRegister(fname, lname, com.qa.cart.utils.StringUtils.generateEmailId(), phoneNumber, passWord, subYesNo);
		 Assert.assertTrue(flag);
	}

}
