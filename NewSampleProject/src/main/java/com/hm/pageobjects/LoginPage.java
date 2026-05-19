package com.hm.pageobjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.hm.testbase.BaseClass;
import com.hm.testutility.DriverUtility;

public class LoginPage extends BaseClass{

	
	public LoginPage() {
		PageFactory.initElements(getDriver(), this);
	}
	
	@FindBy(xpath="//select[@name='login_type']") private WebElement roleDropdown;
	@FindBy(xpath="//input[@name='email'][@type='text']") private WebElement emailField;
	@FindBy(xpath="//input[@name='password'][@type='password']") private WebElement passwordField;
	@FindBy(xpath="//button[@type='submit']") private WebElement loginBtn;
	
	
	
	public void selectRoleDropdown(int index)
	{
		
		DriverUtility.getInstance().selectByIndex(roleDropdown, index);
	}
	
	public void enterEmail(String emailId)
	{
		DriverUtility.getInstance().fill(emailField, emailId);
	}
	
	public void enterPassword(String password)
	{
		DriverUtility.getInstance().fill(passwordField, password);
	}
	
	public void clickLogin()
	{
		DriverUtility.getInstance().clickElement(loginBtn);
	}
	
	public void doLogin(int index,String emailId,String password)
	{
		selectRoleDropdown(index);
		
		enterEmail(emailId);
		
		enterPassword(password);
		
		clickLogin();
	}
}
