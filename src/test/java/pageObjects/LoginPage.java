package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) 
	{
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//input[@id='input-email']") 
	private WebElement eMailAddress;
	
	@FindBy(xpath="//input[@id='input-password']") 
	private WebElement pasword;

	@FindBy(xpath="//input[@value='Login']")
	private WebElement btnlogin;
	
	public void setemailaddress(String email)
	{
		eMailAddress.sendKeys(email);
	}
	
	public void setpassword(String password)
	{
		pasword.sendKeys(password);
	}
	public void btnclick()
	{
		btnlogin.click();
	}
	
}
