package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

		public LoginPage(WebDriver driver) {
			super(driver);
	}
		@FindBy(xpath="//input[@id='input-email']")WebElement EMailtxt;
		@FindBy(xpath="//input[@id='input-password']") WebElement Passwordtxt;
		@FindBy(xpath="//input[@value='Login']") WebElement Loginbtn;
		public void ClickEmail(String email) {
			EMailtxt.sendKeys(email);
		}
		public void ClickPassword(String pwd) {
			Passwordtxt.sendKeys(pwd);
		}
		public void ClickLogin() {
			Loginbtn.click();
		}

}
