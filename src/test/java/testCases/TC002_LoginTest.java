package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testbase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	@Test(groups={"sanity","master"})
	public void Verify_Login() {
		logger.info("*********Starting TC_002_LoginTest*********");
		try {
		//Homepage
		HomePage hp=new HomePage(driver);
		hp.ClickmyAccount();
		hp.ClickLogin();
		//Login
		LoginPage lp=new LoginPage(driver);
		lp.ClickEmail(p.getProperty("email"));
		lp.ClickPassword(p.getProperty("password"));
		lp.ClickLogin();
		//myaccount
		MyAccountPage mac=new MyAccountPage(driver);
		boolean targetpage =mac.Ismyaccountpageexist();
		Assert.assertEquals(targetpage, true,"Login Failed");
		}
		catch(Exception e) {
			Assert.fail();
	}
		logger.info("*********Finished TC_002_LoginTest*********");
		
		
		
		
		
		
		
		
		
	}

}
