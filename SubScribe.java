package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Utils.JavaScriptUtil;

public class SubScribe {

	WebDriver driver;
	JavaScriptUtil jsUtil;
	
	public SubScribe (WebDriver driver) {
		this.driver=driver;
		this.jsUtil = new JavaScriptUtil(driver);
	}
	
	private By Subsc = By.xpath("//h2[text()=\"Subscription\"]");
	private By mail = By.xpath("//input[@id=\"susbscribe_email\"]");
	private By Arrow = By.xpath("//button[@id=\"subscribe\"]");
	
	public void subscribe() {
        WebElement subsc = driver.findElement(Subsc);
        
        // Use JavaScriptUtil to scroll to the element
        jsUtil.scrollToElement(subsc);
		
	}
	
	public void email() {
		driver.findElement(mail).clear();
		driver.findElement(mail).sendKeys("cinder@yopmail.com");
		driver.findElement(Arrow).click();
	}
	
}
