package com.hm.testbase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();

	public void setDriver(String browserName) {
		if (browserName.equalsIgnoreCase("chrome")) {
			System.setProperty(Constants.CHROME_DRIVER_KEY, Constants.CHROME_DRIVER_PATH);
			driver.set(new ChromeDriver());
		}

		else if (browserName.equalsIgnoreCase("edge")) {
			System.setProperty(Constants.EDGE_DRIVER_KEY, Constants.EDGE_DRIVER_PATH);
			driver.set(new EdgeDriver());
		}

		else if (browserName.equalsIgnoreCase("firefox")) {
			System.setProperty(Constants.FIREFOX_DRIVER_KEY, Constants.FIREFOX_DRIVER_PATH);
			driver.set(new FirefoxDriver());
		} else {
			System.out.println("Please check the browser setup");
			throw new RuntimeException("Failed to load the browser -" + browserName);

		}
	}

	public WebDriver getDriver() {
		return driver.get();
	}
}
