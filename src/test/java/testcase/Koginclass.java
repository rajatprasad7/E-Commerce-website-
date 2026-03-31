package testcase;

import org.testng.annotations.Test;

import PageObjectModel.Register;

public class Koginclass extends Baseclass {
	@Test(priority=3)
	public void  Kogin() {
		driver.get(url);
		Register ko=new Register(driver);
		ko.holo1();
		ko.holo2();
		ko.holo3("Komal3311@gkomal.com");
		ko.holo4("Komal#212#");
		ko.holo5();
	}

}
