package Revathy.MyAssessment;

import java.time.Duration;
import TestData.testdata;


import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Pages.LoginPg;
import Pages.Signin;
import Test.BaseClass;
import TestData.testdata;

public class SignUP extends BaseClass {
	
	@Test (priority=0)
	public void login() {
		Signin signuptheaccount = new Signin(driver);
		signuptheaccount.clickloginbtn();
		signuptheaccount.signupnewuser(testdata.UserName,testdata.mail);
		signuptheaccount.enterpassword(testdata.password);
		signuptheaccount.dateofbirth();
		signuptheaccount.familydetails(testdata.firstName,testdata.lastName,testdata.add);
		signuptheaccount.countrycheck(testdata.state,testdata.city,testdata.zip);
		signuptheaccount.createaccount();
		
	}
	
}




