package Revathy.MyAssessment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Pages.TcVerify;
import Test.BaseClass;

public class TestcaseVerify extends BaseClass{
	
	@Test (priority =0)
	public void verifyTC() {
		TcVerify tc=new TcVerify(driver);
		tc.Verify();
		tc.feedback();
		    
	}
	
	
	

}
