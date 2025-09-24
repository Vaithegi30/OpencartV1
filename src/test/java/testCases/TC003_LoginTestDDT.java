package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

/* Data is valid - login success - test pass - logout
 login fail - test fail 
Data is invalid -- login fail -- test pass 
	  login sucess --test fail logout
*/

public class TC003_LoginTestDDT extends BaseClass 
{
	@Test(dataProvider = "LoginData" , dataProviderClass = DataProviders.class, groups="DataDriven") //getting dataprovider from differenct package we need to add class name also
	public void verifylogintest_ddt(String email, String pwd, String Expected_result)
	{
		logger.info("***Starting TC003_LoginTestDDT***");
		try {
	//homePage
		HomePage hp = new HomePage(driver);
		hp.clickmyAccount();
		hp.clicklogin();
		
		//LoginPage
		LoginPage lp = new LoginPage(driver);
		lp.setemailaddress(email);
		lp.setpassword(pwd);
		lp.btnclick();
		
		//MyAccountPage
		MyAccountPage myap = new MyAccountPage(driver);
		boolean targetpage =myap.myaccountheadexist();
		
		/* Data is valid - login success - test pass - logout
		 				   login fail - test fail 
		   Data is invalid -- login fail -- test pass 
		   					  login sucess --test fail logout
		 */
		if(Expected_result.equalsIgnoreCase("Valid"))
		{
			if(targetpage==true)
			{
				Assert.assertTrue(true);
				myap.clicklogout();
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		if(Expected_result.equalsIgnoreCase("invalid"))
		{
			if(targetpage==true)
			{
				Assert.assertTrue(false);
				myap.clicklogout();
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		}
		catch (Exception e) {
			Assert.fail();
		}
		logger.info("***Ends TC003_LoginTestDDT***");
	}
	
}
