package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class MyAccountPage extends BasePage

{

	public MyAccountPage(WebDriver driver)
	{
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath="//h2[.='My Account']")
	private WebElement myaccheading;
	
	@FindBy(xpath="//div[@class='list-group']//a[.='Logout']")
	private WebElement linkLogout;
	
	public boolean myaccountheadexist()
	{
		
		
		 try{
		 return(myaccheading.isDisplayed());
		 }
		 catch(Exception e)
		 {
		 return false;
		 }
	}
	
	public void clicklogout()
	{
		linkLogout.click();
	}
}
