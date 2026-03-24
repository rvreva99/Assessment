package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPg {
	
	WebDriver driver;
	 public LoginPg (WebDriver driver) {
		 this.driver = driver;
	 }
	
	 private By lg = By.xpath("//a[text()=' Signup / Login']");
	 private By mail = By.xpath("//input[@data-qa='login-email']");
	 private By PW = By.xpath("//input[@data-qa='login-password']");
	 private By log = By.xpath("//button[text()='Login']");
	 
	 public void login(){
		 driver.findElement(lg).click();
		 
	 }
		 
     public void setup(String string) {
    	 driver.findElement(mail).clear();
    	 driver.findElement(mail).sendKeys("use@yopmail.com");
     }
     
     public void password(String string) {
    	 driver.findElement(PW).clear();
    	 driver.findElement(PW).sendKeys("Work");
    	 
     }
     
     public void in() {
    	 driver.findElement(log).click();
    	 
     }
     
    	 
     }
     
     
	 


