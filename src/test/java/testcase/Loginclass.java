package testcase;

import org.testng.annotations.Test;

import PageObjectModel.Loginpage;

public class Loginclass  extends Baseclass{
	@Test(priority=1)
	public void joko() {
		driver.get(url);
		Loginpage lo=new Loginpage(driver);
		lo.hello1();
		lo.hello2();
		lo.hello3("KoMal");
		lo.hello4("Prasad");
		lo.hello5("Komal3311@gkomail.com");
		lo.hello6("7899445561255");
		lo.hello7("Komal#212#");
		lo.hello8("Komal#212#");
		lo.hello9();
		lo.hello10();
		lo.hello11();
	}
	@Test

	public void joko1() {
		driver.get(url);
		Loginpage llo=new Loginpage(driver);
		llo.hello5("Komal1331@gkomal.com");
		
	}
}
