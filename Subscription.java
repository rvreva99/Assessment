package Revathy.MyAssessment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Pages.SubScribe;
import Test.BaseClass;

public class Subscription extends BaseClass{
	
	@Test (priority = 0)
	public void subscribe() {
		
		SubScribe Sub = new SubScribe(driver);
        Sub.subscribe();
        Sub.email();

}
	
}
