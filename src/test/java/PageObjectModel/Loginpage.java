package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	public WebDriver ldriver;
	public Loginpage(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}

@FindBy(xpath="/html[1]/body[1]/nav[1]/div[1]/div[2]/ul[1]/li[2]/a[1]/span[1]")  WebElement myAccount;
@FindBy(xpath="//a[normalize-space()='Register']") @CacheLookup private WebElement register;
@FindBy(xpath="//input[@id='input-firstname']") @CacheLookup private WebElement firstName;
@FindBy(xpath="//input[@id='input-lastname']") @CacheLookup private WebElement lastName;
@FindBy(xpath="//input[@id='input-email']") @CacheLookup private WebElement Mail;

@FindBy(xpath="//input[@id='input-telephone']") @CacheLookup private WebElement telephone;

@FindBy(xpath="//input[@id='input-password']") @CacheLookup private WebElement password;
@FindBy(xpath="//input[@id='input-confirm']") @CacheLookup private WebElement passwordConfirm;
@FindBy(xpath="//label[normalize-space()='Yes']") @CacheLookup private WebElement yes;
@FindBy(xpath="//input[@name='agree']") @CacheLookup private WebElement agree;
@FindBy(xpath="//input[@value='Continue']") @CacheLookup private WebElement Continue;

public void hello1() {
	myAccount.click();
}
public void hello2() {
	register.click();
}
public void hello3(String name) {
	firstName.sendKeys(name);
}
public void hello4(String name) {
	lastName.sendKeys(name);
}
public void hello5(String name) {
	Mail.sendKeys(name);
}
public void hello6(String name) {
	telephone.sendKeys(name);
}
public void hello7(String name) {
	password.sendKeys(name);
}
public void hello8(String name) {
	passwordConfirm.sendKeys(name);
}
public void hello9() {
	yes.click();
}
public void hello10() {
	agree.click();
}
public void hello11() {
	Continue.click();
}





}
