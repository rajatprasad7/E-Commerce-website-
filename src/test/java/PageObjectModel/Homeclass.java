package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homeclass {
	public WebDriver ldriver;
	public Homeclass(WebDriver rdriver) {
     ldriver =rdriver;
     PageFactory.initElements(rdriver, this);
	}

@FindBy(xpath="//img[@title='naveenopencart']") @CacheLookup private WebElement naveenopencart;
@FindBy(xpath="//input[@placeholder='Search']") @CacheLookup private WebElement Search;
@FindBy(xpath="//button[@class='btn btn-default btn-lg']") @CacheLookup private WebElement search;
@FindBy(xpath="//button[@class='btn btn-inverse btn-block btn-lg dropdown-toggle']") @CacheLookup private WebElement Item;
@FindBy(xpath="//a[normalize-space()='Desktops']") @CacheLookup private WebElement desktops;
@FindBy(xpath="//a[normalize-space()='Laptops & Notebooks']") @CacheLookup private WebElement laptopsNotebooks;
@FindBy(xpath="//a[normalize-space()='Components']") @CacheLookup private WebElement components;
@FindBy(xpath="//a[normalize-space()='Tablets']") @CacheLookup private WebElement tablets;
@FindBy(xpath="//a[normalize-space()='Software']") @CacheLookup private WebElement software;
@FindBy(xpath="//a[normalize-space()='Phones & PDAs']") @CacheLookup private WebElement phonesPDAs;
@FindBy(xpath="//a[normalize-space()='Cameras']") @CacheLookup private WebElement cameras;
@FindBy(xpath="//a[normalize-space()='MP3 Players']") @CacheLookup private WebElement mP3Players;

@FindBy(xpath="//a[normalize-space()='About Us']") @CacheLookup private WebElement aboutUs;
@FindBy(xpath="//a[normalize-space()='Delivery Information']") @CacheLookup private WebElement deliveryInformation;
@FindBy(xpath="//a[normalize-space()='Privacy Policy']") @CacheLookup private WebElement privacyPolicy;
@FindBy(xpath="//a[normalize-space()='Terms & Conditions']") @CacheLookup private WebElement termsConditions;
@FindBy(xpath="//a[normalize-space()='Contact Us']") @CacheLookup private WebElement contactUs;
@FindBy(xpath="//a[normalize-space()='Returns']") @CacheLookup private WebElement returns;
@FindBy(xpath="//a[normalize-space()='Site Map']") @CacheLookup private WebElement siteMap;
@FindBy(xpath="//a[normalize-space()='Brands']") @CacheLookup private WebElement brands;
@FindBy(xpath="//a[normalize-space()='Gift Certificates']") @CacheLookup private WebElement giftCertificates;
@FindBy(xpath="//a[normalize-space()='Affiliate']") @CacheLookup private WebElement affiliate;
@FindBy(xpath="//a[normalize-space()='Specials']") @CacheLookup private WebElement specials;

@FindBy(xpath="//a[contains(text(),'My Account')]") @CacheLookup private WebElement myAccount;
@FindBy(xpath="//a[normalize-space()='Order History']") @CacheLookup private WebElement orderHistory;
@FindBy(xpath="//a[normalize-space()='Wish List']") @CacheLookup private WebElement wishList;
@FindBy(xpath="//a[normalize-space()='Newsletter']") @CacheLookup private WebElement newsletter;
public boolean Home1() {
	return naveenopencart.isDisplayed();
	
}
public boolean Home2() {
	return Search.isDisplayed();
	
}
public boolean Home3() {
	return search.isDisplayed();
	
}
public boolean Home4() {
	return Item.isDisplayed();
	
}
public void Home5() {
desktops.click();
	
	
}
public void   Home6() {
	laptopsNotebooks.click();
	
	
}
public void   Home7() {
	components.click();
	
	
}
public void   Home8() {
	tablets.click();
	
	
}
public void   Home9() {
	software.click();
	
	
}
public void   Home10() {
	phonesPDAs.click();
	
	
}
public void   Home11() {
	cameras.click();
	
	
}
public void   Home12() {
	mP3Players.click();
	
	
}
public void   Home13() {
	aboutUs.click();
	
	
}
public void   Home14() {
	deliveryInformation.click();
	
	
}

public void   Home15() {
	privacyPolicy.click();
	
	
}

public void   Home16() {
	termsConditions.click();
	
	
}

public void   Home17() {
	contactUs.click();
	
	
}

public void   Home18() {
	returns.click();
	
	
}
public void   Home19() {
	siteMap.click();
	
	
}

public void   Home20() {
	brands.click();
	
	
}

public void   Home21() {
	giftCertificates.click();
	
	
}

public void   Home22() {
	affiliate.click();
	
	
}

public void   Home23() {
	specials.click();
	
	
}

public void   Home24() {
	myAccount.click();
	
	
}

public void   Home25() {
	orderHistory.click();
	
	
}










}
