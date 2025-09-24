package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {
	WebDriver driver;
	public HomePage(WebDriver driver) 
	{
		super(driver);
		
	}
	@FindBy(xpath="//span[normalize-space()='My Account']") 
	private WebElement myAccount;
	
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']") 
	private WebElement register;
	

	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']") 
	private WebElement login;

	
	public void clickmyAccount()
	{
		myAccount.click();
	}	
	
	public void clickregister()
	{
		register.click();
	}
	public void clicklogin()
	{
		login.click();
	}
}
