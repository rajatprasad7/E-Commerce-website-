package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logout {
	public WebDriver ldriver;
	  public Logout(WebDriver rdriver) {
		  ldriver=rdriver;
		  PageFactory.initElements(rdriver, this);
	  }
	  @FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/ul/li[5]/a") WebElement koko;
	  
	  public void ho1() {
		  koko.click();
	  }

}
