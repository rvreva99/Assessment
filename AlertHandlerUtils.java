package Utils;

	
	import org.openqa.selenium.Alert;
	import org.openqa.selenium.WebDriver;

	public class AlertHandlerUtils {
	    WebDriver driver;

	    // Constructor
	    public void AlertHandler(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Accept simple/confirmation alert
	    public void acceptAlert() {
	        Alert alert = driver.switchTo().alert();
	        alert.accept();
	    }

	    // Dismiss alert
	    public void dismissAlert() {
	        Alert alert = driver.switchTo().alert();
	        alert.dismiss();
	    }

	    // Get text from alert
	    public String getAlertText() {
	        Alert alert = driver.switchTo().alert();
	        return alert.getText();
	    }

	    // Send text to prompt alert
	    public void sendTextToAlert(String text) {
	        Alert alert = driver.switchTo().alert();
	        alert.sendKeys(text);
	        alert.accept();
	    }
	}


