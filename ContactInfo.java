package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactInfo {
	
	WebDriver driver;
	
	public ContactInfo (WebDriver driver) {
	this.driver=driver;
	}
	
	private By Contract =By.xpath("//a[text()=' Contact us']");
	private By name = By.xpath("//input[@name=\"name\"]");
	private By sub = By.xpath("//input[@name=\"subject\"]");
	private By text = By.xpath("//textarea[@id=\"message\"]");
	private By submit = By.xpath("//input[@type=\"submit\"]");

	
	public void info() {
		driver.findElement(Contract).click();
		driver.findElement(name).clear();
		driver.findElement(name).sendKeys("Me");
		driver.findElement(sub).clear();
		driver.findElement(sub).sendKeys("Need Information");
		driver.findElement(text).clear();
		driver.findElement(text).sendKeys("I want to know more about the products");
	}
	
     public void submit() {
	  driver.findElement(submit).click();
  }
}
