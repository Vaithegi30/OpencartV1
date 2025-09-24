package testCases;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass
{

	@Test(groups = {"Sanity" , "All"})
public void verify_account_registration()
{
		try {
		logger.info("*** Starting TC001_AccountRegistrationTest ***");
		HomePage hp = new HomePage(driver);
		hp.clickmyAccount();
		logger.info("Clicked Account Link");
		hp.clickregister();
		logger.info("Clicked Register Link");
		
		AccountRegistrationPage reg_page =new AccountRegistrationPage(driver);
		logger.info("Inputtin Text Field");
		reg_page.FirstName(randomString());
		reg_page.LastName(randomString());
		reg_page.Email(randomString()+"@gmail.com");
		reg_page.telephone(randomnumeric());
		String password = randomalphanumeric();
		reg_page.password(password);
		reg_page.passwordconfirm(password);
		reg_page.click_chkbox();
		reg_page.btn_continue();
		
		logger.info("Validating confirmation message");
		String confrim_msg =reg_page.confrimation_msg();
		
		Assert.assertEquals(confrim_msg, "Your Account Has Been Created!");
		}
		catch (Exception e)
		{
			logger.error("Test failed ");
			logger.debug("Debug Logs");
			Assert.fail();
		}
		logger.info("*** Finished TC001_AccountRegistrationTest *** ");
	
}
	
}
