package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testbase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	 

	 @Test(groups={"regression","master"})
	public void verify_account_registration() {
		 logger.info("*******Starting TC_001_AccountRegistrationTest*********");
		 try {
		 HomePage Hp=new HomePage(driver);
		 Hp.ClickmyAccount();
		 logger.info("**Clicked on MyAccount Link****");
		 Hp.ClickRegister();
		 logger.info("**Clicked on Register Link****");
		 AccountRegistrationPage ARP=new AccountRegistrationPage(driver);
		 logger.info("**Proving Customer Details****");
		 ARP.setfirstname(randomstring().toUpperCase());
		 ARP.setlastname(randomstring().toUpperCase());
		 ARP.setemail(randomstring()+"@gmail.com");
		 ARP.settelephnno(randomnumber());
		String password= randomalphanumeric();
		 ARP.setpassword(password);
		 ARP.setconfirmpassword(password);
		 ARP.setcheckagreebtn();
		 ARP.setcontinuebtn();
		 logger.info("**Validating ERxpected Message****");
		String Confmsg =ARP.getconfirmationmsg();
		if (Confmsg.equals("Congratulations! Your new account has been successfully created!")) {
			Assert.assertTrue(true);
		}
		else {
			logger.error("Test Failed...");
			 logger.debug("Debug logs.....");
			 Assert.assertTrue(false);
			
		}
		
		//Assert.assertEquals(Confmsg,"Congratulations! Your new account has been successfully created!");
		 }
		 catch(Exception e) {
			 
			 Assert.fail();
		 }
		 logger.info("******Finished TC001_AccountRegistrationTest*******");
	}
	 
	
}
