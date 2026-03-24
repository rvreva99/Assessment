package Utils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptUtil {

    WebDriver driver;
    JavascriptExecutor js;

    // Constructor
    public JavaScriptUtil(WebDriver driver) {
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
    }

    // Click using JavaScript
    public void clickElement(WebElement element) {
        js.executeScript("arguments[0].click();", element);
    }

    // Scroll to element
    public void scrollToElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // Scroll by pixels
    public void scrollByPixel(int x, int y) {
        js.executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
    }

    // Get page title using JS
    public String getTitleByJS() {
        return js.executeScript("return document.title;").toString();
    }
}