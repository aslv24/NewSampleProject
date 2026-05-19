package com.hm.testrunner;

import org.openqa.selenium.WebDriver;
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
	@Test
	public void runTheTest(@Optional("chrome") String browser) {
		BaseClass base = new BaseClass();
		base.setDriver(browser);
		DriverUtility.getInstance().maximize();
		DriverUtility.getInstance().setImplicitlyWait();
		DriverUtility.getInstance().openUrl(Constants.PAGE_URL);
		System.out.println(DriverUtility.getInstance().getPageTitle());
		System.out.println(DriverUtility.getInstance().getPageCurrenturl());
		
		LoginPage loginPage=new LoginPage();
		loginPage.doLogin(1, "admin@mail.com", "Password@123");
	}
}
