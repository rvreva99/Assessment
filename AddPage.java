package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AddPage {

	WebDriver driver;
	
	public AddPage(WebDriver driver) {
		this.driver=driver;
	}
	
	private By add = By.xpath("//a[text()=' Cart']");
	private By linktobuy = By.xpath("//u[text()='here']");
	private By View = By.xpath("//*[contains(text(),'Blue Top')]/ancestor::div[contains(@class,'product')]//a[contains(text(),'View Product')]");
	private By cart = By.xpath("//button[@type='button']");
	private By PLP = By.xpath("//u[text()='View Cart']");
	private By table = By.xpath("//table[@id=\"cart_info_table\"]");
	private By rows = By.tagName(".//tr");
	private By cols = By.xpath(".//th|.//td");


public void add() {
	
	driver.findElement(add).click();
	driver.findElement(linktobuy).click();
	driver.findElement(View).click();
	driver.findElement(cart).click();
}
public void verify() {
	driver.findElement(PLP).click();
	List <WebElement> rowlist = driver.findElements(rows);
	for (WebElement row:rowlist) {
		List<WebElement> collist = driver.findElements(cols);
		
		for (WebElement col:collist) {
			System.out.println(col.getText() + "");
		}
		
		System.out.println();
}
	
}}
