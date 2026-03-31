package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Register {
	public WebDriver ldriver;
	public Register(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver,this);
		
	}

@FindBy(xpath="//a[@title='My Account']")  WebElement Account;
@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']") @CacheLookup private WebElement Login;
@FindBy(xpath="//input[@id='input-email']") @CacheLookup private WebElement MailAddress;
@FindBy(xpath="//input[@id='input-password']") @CacheLookup private WebElement password;
@FindBy(className="btn-primary") @CacheLookup private WebElement login;

public void holo1() {
	Account.click();
}
public void holo2() {
	Login.click();
}
public void holo3(String name) {
	MailAddress.sendKeys(name);
}
public void holo4(String name) {
	password.sendKeys(name);
}
public void holo5() {
	login.click();
}
}
