package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC002_LoginTest extends BaseClass
{
	
	@Test(groups = {"Regression","All"})
public void verify_Login()
{
	logger.info("***Started TC002_LoginTest*** ");
	try {
	//homePage
	HomePage hp = new HomePage(driver);
	hp.clickmyAccount();
	hp.clicklogin();
	//LoginPage
	LoginPage lp = new LoginPage(driver);
	lp.setemailaddress(p.getProperty("email"));
	Thread.sleep(2000);
	lp.setpassword(p.getProperty("password"));
	lp.btnclick();
	
	//MyAccountPage
	MyAccountPage myap = new MyAccountPage(driver);
	boolean targetpage =myap.myaccountheadexist();
	Assert.assertTrue(targetpage);
	}
	catch (Exception e)
	{
		Assert.fail();
	}
	logger.info("***Fineshed TC002_LoginTest*** ");
}
}
