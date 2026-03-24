package Utils;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;

	import java.time.Duration;

	public class Dropdownutils {

	    WebDriver driver;
	    WebDriverWait wait;

	    // Constructor to pass driver and init wait
	    public Dropdownutils(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    // Generic method to select dropdown by visible text
	    public void selectByVisibleText(WebElement element, String visibleText) {
	    	try {
	            // Wait until element is visible
	            wait.until(ExpectedConditions.visibilityOf(element));
	            Select select = new Select(element);
	            select.selectByVisibleText(visibleText);
	            System.out.println("Selected '" + visibleText + "' from dropdown.");
	        } catch (Exception e) {
	            System.out.println("Failed to select from dropdown: " + e.getMessage());
	        }
	    }
	            
	            

	    
	        public void selectByIndex(WebElement month, int index) {
	            try {
	                WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(month));
	                Select select = new Select(dropdown);
	                select.selectByIndex(index);
	                System.out.println("Selected by index: " + index);
	            } catch (Exception e) {
	                System.out.println("Failed to select by index: " + e.getMessage());
	            }
	        }

	        // 3️⃣ Select by value attribute
	        public void selectByValue(WebElement year, String i) {
	            try {
	                WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(year));
	                Select select = new Select(dropdown);
	                select.selectByValue(i);
	                System.out.println("Selected by value: " + i);
	            } catch (Exception e) {
	                System.out.println("Failed to select by value: " + e.getMessage());
	            }
	        }

			
			}
	
			
