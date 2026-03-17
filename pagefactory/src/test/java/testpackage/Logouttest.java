package testpackage;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepackage.Basetest;
import pagepackage.Logoutpage;

public class Logouttest extends Basetest {

	@Test
	public void Logout()
	{
		Logoutpage page=new Logoutpage(driver);
		page.Logout();
		page.alert();
		
		
		String currenturl=driver.getCurrentUrl();
	    String expectedurl="https://www.qaplayground.com/bank";
		Assert.assertEquals(currenturl,expectedurl,"Webpage is not loaded");
		System.out.println("Logged out Successfully");
		
		
	}
}
