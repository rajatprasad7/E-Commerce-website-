package testcase;

import org.testng.annotations.Test;

import PageObjectModel.Logout;

public class Logoutclass  extends Baseclass{
@Test

public void hihi() {
	driver.get(url);
	Logout no=new Logout(driver);
	 no.ho1();
}
}
