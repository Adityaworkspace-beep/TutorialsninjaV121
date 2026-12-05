package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

@FindBy(xpath="//input[@id='input-firstname']")  WebElement txtfirstName;
@FindBy(xpath="//input[@id='input-lastname']")  WebElement txtlastName;
@FindBy(xpath="//input[@id='input-email']")  WebElement txteMail;
@FindBy(xpath="//input[@id='input-telephone']")  WebElement txttelephone;
@FindBy(xpath="//input[@id='input-password']")  WebElement txtpassword;
@FindBy(xpath="//input[@id='input-confirm']")  WebElement txtpasswordConfirm;
@FindBy(xpath="//input[@name='agree']")  WebElement checkedagree;
@FindBy(xpath="//input[@value='Continue']") WebElement btncontinue;
@FindBy(xpath="//p[contains(text(),'Your new account has been successfully created!')]") WebElement msgconfirmation;

public void setfirstname(String fname) {
	txtfirstName.sendKeys(fname);
}
public void setlastname(String lname) {
	txtlastName.sendKeys(lname);
}
	public void setemail(String email) {
		txteMail.sendKeys(email);
		
	}	public void  settelephnno(String tel) {
		
		txttelephone.sendKeys(tel);
}
public void setpassword(String pwd) {
	txtpassword.sendKeys(pwd);
}
public void setconfirmpassword(String Cnfpwd) {
	txtpasswordConfirm.sendKeys(Cnfpwd);
}
public void  setcheckagreebtn() {
	checkedagree.click();	
}
public void setcontinuebtn() {
	btncontinue.click();
}
public String getconfirmationmsg() {
	try {
		return(msgconfirmation.getText());
	}
	catch(Exception e) {
		return(e.getMessage());
}
}
}
