package Revathy.MyAssessment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Pages.AddPage;
import Test.BaseClass;

public class AddToCart extends BaseClass{

	@Test (priority = 0)
	public void add() {
		
		AddPage add = new AddPage(driver);
		add.add();
		add.verify();
		
		
			
			
		
		
		
	}
		
		
		
		
		
	}




