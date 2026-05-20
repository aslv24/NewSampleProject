package com.hm.testrunner;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.hm.pageobjects.LoginPage;
import com.hm.testbase.BaseClass;
import com.hm.testbase.Constants;
import com.hm.testutility.DriverUtility;


public class SampleRun {

	WebDriver driver;
	
	@Parameters({ "browser" })
	@BeforeTest
	public void setup(@Optional("chrome") String browser)
	{
		BaseClass base = new BaseClass();
		base.setDriver(browser);
		DriverUtility.getInstance().maximize();
		DriverUtility.getInstance().setImplicitlyWait();
		DriverUtility.getInstance().openUrl(Constants.PAGE_URL);
	}
	
	@Test(priority = 1)
	public void getPageTitle() {
		String pageTitle = DriverUtility.getInstance().getPageTitle();
		Assert.assertEquals(pageTitle, "Login | Hospital Management System");
		System.out.println(pageTitle);
	}

	@Test(priority = 2)
	public void getPageCurrenturl() {
		String pageCurrenturl = DriverUtility.getInstance().getPageCurrenturl();
		System.out.println(pageCurrenturl);
		Assert.assertEquals(pageCurrenturl, "http://localhost/hmsci/");
	}
	
	@Test(priority = 3)
	public void verifyLogin() {
		LoginPage loginPage=new LoginPage();
		loginPage.doLogin(1, "admin@mail.com", "Password@123");
	}
}
