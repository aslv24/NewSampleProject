package com.hm.testrunner;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.hm.testbase.BaseClass;
import com.hm.testbase.Constants;

public class SampleRun {

	WebDriver driver;

	@Parameters({ "browser" })
	@Test
	public void runTheTest(@Optional("chrome") String browser) {
		BaseClass base = new BaseClass();
		base.setDriver(browser);
		driver = base.getDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Constants.LONG_WAIT, TimeUnit.SECONDS);
		driver.get(Constants.PAGE_URL);

		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());

		WebElement element = driver.findElement(By.name("q"));
		element.sendKeys("infomats");
	}
}
