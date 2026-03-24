package Revathy.MyAssessment;
import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Pages.LoginPg;
import Pages.Signin;
import Test.BaseClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Pages.ContactInfo;

public class ContactUs extends BaseClass {
	@Test (priority = 0)
	public void contact() {
		ContactInfo ci = new ContactInfo(driver);
		ci.info();
		ci.submit();
		
	}

	
}