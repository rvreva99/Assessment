package Test;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	
	 
		public WebDriver driver;
		
		@BeforeClass
		public void launch() throws Throwable {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://automationexercise.com");
		System.out.println(driver.getTitle());
		
		}

	

	
	   @AfterClass
	   public void ClosetheApp(){
		driver.quit();
	}
	
		}
		
		
	
		

	
	
	
	
		
		
		
	
	


