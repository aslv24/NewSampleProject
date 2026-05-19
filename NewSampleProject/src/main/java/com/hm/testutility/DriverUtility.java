package com.hm.testutility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

import com.hm.testbase.BaseClass;
import com.hm.testbase.Constants;

public class DriverUtility extends BaseClass {
	
	private static DriverUtility driverUtility;
	
	private DriverUtility() {
		
	}

	public static DriverUtility getInstance()
	{
		if(driverUtility==null)
		{
			driverUtility=new DriverUtility();
		}
		return driverUtility;
	}
	public void maximize() {
		getDriver().manage().window().maximize();
	}

	public void setImplicitlyWait() {
		getDriver().manage().timeouts().implicitlyWait(Constants.LONG_WAIT, TimeUnit.SECONDS);
	}

	public void setImplicitlyWait(int time) {
		getDriver().manage().timeouts().implicitlyWait(time, TimeUnit.SECONDS);
	}

	public void openUrl(String url) {
		getDriver().get(url);
	}

	public String getPageTitle() {
		return getDriver().getTitle();
	}

	public String getPageCurrenturl() {
		return getDriver().getCurrentUrl();
	}

	public void clickElement(WebElement element) {
		element.click();
	}

	public void clearElement(WebElement element) {
		element.clear();
	}

	public void fill(WebElement element, String value) {
		element.sendKeys(value);
	}

	public String getText(WebElement element) {
		return element.getText();
	}

	public void acceptAlert() {
		getDriver().switchTo().alert().accept();
	}

	public void dismissAlert() {
		getDriver().switchTo().alert().dismiss();
	}

	public String getTextAlert() {
		return getDriver().switchTo().alert().getText();
	}

	public void fillAlert(String value) {
		getDriver().switchTo().alert().sendKeys(value);
	}

	public void switchToFrame(int frameIndex) {
		getDriver().switchTo().frame(frameIndex);
	}

	public void switchToFrame(String frameNameOrId) {
		getDriver().switchTo().frame(frameNameOrId);
	}

	public void switchToFrame(WebElement element) {
		getDriver().switchTo().frame(element);
	}

	public void leaveFrame() {
		getDriver().switchTo().defaultContent();
	}

	public void switchToWindow(int indexOfWindow) {
		Set<String> totalAllWindows = getDriver().getWindowHandles();
		ArrayList<String> windows = new ArrayList<String>(totalAllWindows);
		getDriver().switchTo().window(windows.get(indexOfWindow));
	}

	public String captureScreenshot(String fileName) {
		String filePath = Constants.SCR_DIR + fileName + Constants.SCR_TYPE;
		TakesScreenshot screen = (TakesScreenshot) getDriver();
		File screenshotAs = screen.getScreenshotAs(OutputType.FILE);
		File screenshotTo = new File(filePath);
		try {
			FileHandler.copy(screenshotAs, screenshotTo);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			throw new RuntimeException("Undefined Exception");
		}
		return screenshotTo.getAbsolutePath();
	}
	
	public void selectByIndex(WebElement element,int index)
	{
		new Select(element).selectByIndex(index);
	}
	
	public void selectByValue(WebElement element,String value)
	{
		new Select(element).selectByValue(value);
	}
	
	public void selectByVisibleText(WebElement element,String visibleText)
	{
		new Select(element).selectByVisibleText(visibleText);
	}
}
