package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TcVerify {

	WebDriver driver;
	
	public TcVerify (WebDriver driver) {
		this.driver=driver;
}

	private By text = By.xpath("//a[text()=\" Test Cases\"]");
	private By feed = By.xpath("//div[@id='feedback']//li[@class='list-group-item']");
	
	public void Verify() {
		driver.findElement(text).click();
	}
	
	public void feedback() {
List<WebElement> feedbackList = driver.findElements(feed); // Get list of feedback elements
        
        // Check if feedback list is not empty
        if (!feedbackList.isEmpty()) {
            // Print the feedback text (example: print the 3rd feedback item)
            System.out.println(feedbackList.get(2).getText());
        } else {
            System.out.println("No feedback found.");
        }
    }
		
	}
	
	
	
	
	
	
	
	
	
