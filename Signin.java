package Pages;

import org.openqa.selenium.By;
import TestData.testdata;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.Dropdownutils;

public class Signin {


	WebDriver driver;
	
	public Signin(WebDriver driver) {
		this.driver=driver;
	    PageFactory.initElements(driver, this);  // <--- This initializes all @FindBy WebElements

		
	}
	
	@FindBy (xpath = "//a[text()=' Signup / Login']")
	private WebElement login;
	
	@FindBy (xpath= "//input[@data-qa='signup-name'] ")
	private WebElement signinname;
	
	@FindBy (xpath = "//input[@data-qa='signup-email']" )
	private WebElement signinemail;
	
	@FindBy (xpath = "//button[@data-qa='signup-button']")
	private WebElement signup;
	
	@FindBy (xpath = "//input[@id='id_gender2']" )
	private WebElement selectgender;
	
	@FindBy (xpath = "//input[@id='name']")
	private WebElement fetchname;
	
	@FindBy (xpath = "//input[@id='email'] ")
	private WebElement fetchemail;
	
	@FindBy (xpath = "//input[@id='password']")
	private WebElement userpassword;
	
	@FindBy (xpath="//select[@id='days']")
	private WebElement date;
	
	@FindBy (xpath = "//select[@id='months']" )
	private WebElement month;
	
	@FindBy (xpath = "//select[@id='years']")
	private WebElement year;
	
	@FindBy (xpath = "//input[@id='first_name']")
	private WebElement firstName;
	
	@FindBy (xpath = "//input[@id='last_name']")
	private WebElement lastName;
	
	@FindBy (xpath = "//input[@id='address1']")
	private WebElement address;
	
	@FindBy (xpath="//select[@id='country']")
	private WebElement city;
	
	@FindBy (xpath ="//input[@id='state'] ")
	private WebElement sTate;
	
	@FindBy (xpath="//input[@id='zipcode']")
	private WebElement zIp;
	
	@FindBy (xpath = "//input[@id='mobile_number']")
	private WebElement moBIle;
	
	@FindBy (xpath = "//button[text()='Create Account']")
	private WebElement createnewuser;
	
	
	
	public void clickloginbtn() {
           login.click();
}
	
	public void signupnewuser(String username , String mail) {
		signinname.sendKeys (username);
		signinemail.sendKeys (mail);
		signup.click();
		
		
		
	}
	
	public void enterpassword(String password) {
		
		selectgender.click();
		fetchname.getText();
		fetchemail.getText();
		userpassword.sendKeys(password);
	}
	
	public void dateofbirth() {
		Dropdownutils dropdownUtils = new Dropdownutils(driver);
		dropdownUtils.selectByVisibleText(date, "21");
		dropdownUtils.selectByIndex(month, 6);
		dropdownUtils.selectByValue(year,"2024");
	}
	
	public void familydetails(String firstname, String lastname, String address) {
		firstName.sendKeys(firstname);
	    lastName.sendKeys(lastname);
	    this.address.sendKeys(address);
	}
	
	
	
	public void countrycheck(String state, String zip, String mobile) {
		Dropdownutils dropdownUtils = new Dropdownutils(driver);
		dropdownUtils.selectByIndex(city, 6);
		sTate.sendKeys(state);
		zIp.sendKeys(zip);
		moBIle.sendKeys(mobile);
	}
	
	public void createaccount() {
		createnewuser.click();	}
	
}
