package com.hm.testbase;

import com.hm.reader.ConfigReader;

public class Constants {

	final public static String CHROME_DRIVER_KEY = ConfigReader.get("driver.chrome.key");

	final public static String CHROME_DRIVER_PATH = ConfigReader.get("driver.chrome.path");

	final public static String EDGE_DRIVER_KEY = ConfigReader.get("driver.edge.key");

	final public static String EDGE_DRIVER_PATH = ConfigReader.get("driver.edge.path");

	final public static String FIREFOX_DRIVER_KEY = ConfigReader.get("driver.firefox.key");

	final public static String FIREFOX_DRIVER_PATH = ConfigReader.get("driver.firefox.path");

	final public static String PAGE_URL = ConfigReader.get("page.url");

	final public static int LONG_WAIT = 30;

	final public static int MEDIUM_WAIT = 20;

	final public static int SHORT_WAIT = 10;
	
	final public static String SCR_DIR = ConfigReader.get("screenshot.dir");

	final public static String SCR_TYPE = ConfigReader.get("screenshot.type");
	
	final public static String REPORT_DIR = ConfigReader.get("report.dir");

	final public static String REPORT_TYPE = ConfigReader.get("report.type");
	
	final public static String CONFIG_PATH = "src/main/resources/config.properties";
}
