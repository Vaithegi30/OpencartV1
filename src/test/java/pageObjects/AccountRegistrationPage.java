package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

	public AccountRegistrationPage(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	private WebElement txt_FirstName;

	@FindBy(xpath="//input[@id='input-lastname']") 
	private WebElement txt_lastName;
	
	@FindBy(xpath="//input[@id='input-email']") 
	private WebElement txt_EMail;
	
	@FindBy(xpath="//input[@id='input-telephone']") 
	 private WebElement txt_telephone;
	
	@FindBy(xpath="//input[@id='input-password']") 
	 private WebElement txt_password;
	
	@FindBy(xpath="//input[@id='input-confirm']") 
	 private WebElement txt_passwordConfirm;
	
	@FindBy(xpath="//input[@name='agree']") 
	private WebElement chk_agree;
	
	@FindBy(xpath="//input[@value='Continue']") 
	 private WebElement btn_continue;
	
	@FindBy(xpath="//h1[.='Your Account Has Been Created!']")
	private WebElement msg_confirmation;
	
	public void FirstName(String Name)
	{
		txt_FirstName.sendKeys(Name);
	}
	
	public void LastName(String Name)
	{
		txt_lastName.sendKeys(Name);
	}
	
	public void Email(String email)
	{
		txt_EMail.sendKeys(email);
	}
	
	public void telephone(String tphone)
	{
		txt_telephone.sendKeys(tphone);
	}
	
	public void password(String password)
	{
		txt_password.sendKeys(password);
	}
	
	public void passwordconfirm(String p_confirm)
	{
		txt_passwordConfirm.sendKeys(p_confirm);
	}
	
	public void click_chkbox()
	{
		chk_agree.click();
	}
	
	public void btn_continue()
	{
		btn_continue.click();
	}
	
	public String confrimation_msg()
	{
		try
		{
			return(msg_confirmation.getText());
		} catch (Exception e) 
		{
			return(e.getMessage());
		}
	}

}
