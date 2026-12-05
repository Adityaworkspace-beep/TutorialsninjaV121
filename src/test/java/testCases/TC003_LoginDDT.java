package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testbase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups="data driven")
	public void Verify_LoginDDT(String email,String pwd,String exp) {
		logger.info("*****Starting TC_003_LoginDDT********");
		try{
		//Homepage
		HomePage hp=new HomePage(driver);
		hp.ClickmyAccount();
		hp.ClickLogin();
		//Login
		LoginPage lp=new LoginPage(driver);
		lp.ClickEmail(email);
		lp.ClickPassword(pwd);
		lp.ClickLogin();
		//myaccount
		MyAccountPage mac=new MyAccountPage(driver);
		boolean targetpage =mac.Ismyaccountpageexist();
		if(exp.equalsIgnoreCase("Valid")) {
			if(targetpage==true) {
				mac.ClickLogout();
				Assert.assertTrue(true);	
			}
			else {
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("Invalid")) {
			if(targetpage==true) {
				mac.ClickLogout();
				Assert.assertTrue(false);
			}
			else {
				Assert.assertTrue(true);
			}
		}
		}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("*****Finished TC_003_LoginDDT********");
		
		}
	}
	
	
