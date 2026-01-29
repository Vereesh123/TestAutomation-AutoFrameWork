package com.qa.cart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.cart.base.BaseTest;
import com.qa.cart.utils.AppConstants;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("EP100: Design the Open cart Login App Page")
@Feature("F101: Design open cart page")
@Story("S01: develop login core features")
public class LoginPageTest extends BaseTest {
	@Description("This is the Login Page Title Test")
	@Link("JIRA:1481")
	@Owner("vereesh")
	@Severity(SeverityLevel.CRITICAL)
	@Test
	public void getPageTitleTest() {
		String pageTitle=loginPage.getPageTitle();
		Assert.assertEquals(pageTitle, AppConstants.LOGIN_PAGE_TITLE);
	}
	
	@Test
	public void getPageUrlTest() {
		String pageUrl=loginPage.getPageUrl();
		Assert.assertTrue(pageUrl.contains(AppConstants.LOGIN_PAGE_FRACTION_URL));
	}
	
	@Test
	public void loginPageHeaderTextTest() {
		  boolean flag=loginPage.checkHederTextisExist();
		  Assert.assertTrue(flag);
	}
	
	@Test
	public void loginPageForgotPwdLinkTest() {
		boolean flag=loginPage.checkForgorPwdLinkExist();
		Assert.assertTrue(flag);
	}
	
	@Test
	public void loginTest() {
		accPage=loginPage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
           boolean flag= accPage.logOutBtnCheck();
           Assert.assertTrue(flag);
	}
	
	
}
