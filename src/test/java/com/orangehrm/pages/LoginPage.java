package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.base.BaseTest;

public class LoginPage extends BasePage{
	
	static WebDriver driver;
	
	public LoginPage() {
		
		super(driver=BaseTest.getDriver());
		addObject("username Textbox", By.name("username"));
		addObject("password Textbox", By.name("password"));
		addObject("Loginbutton",By.xpath("//button[text()=' Login ']"));
	}

}
