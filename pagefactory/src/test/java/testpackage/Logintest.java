package testpackage;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepackage.Basetest;
import pagepackage.Loginpage;

public class Logintest extends Basetest{
	
@Test (groups="smoke")
public void successfullogin()
{
Loginpage log=new Loginpage(driver);
log.entername("admin");
log.enterpassword("admin123");
log.clicklogin();

String url=driver.getCurrentUrl();
Assert.assertEquals(url,"https://www.qaplayground.com/bank");
System.out.println("Browser Launched Successfully");
System.out.println(driver.getTitle());
 }
	
}
