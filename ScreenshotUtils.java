package Utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {
	WebDriver driver;
	public void takeScreenshot(String fileName) throws IOException {
	    File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	    File dest = new File("./screenshots/" + fileName + ".png");
	    FileUtils.copyFile(src, dest);
	}

}
