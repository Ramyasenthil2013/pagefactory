package pagepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import basepackage.Basepage;

public class Logoutpage extends Basepage {
	
	By logout=By.id("logout-btn");
	
	public Logoutpage(WebDriver driver)
	{
		super(driver);
	}

	public void Logout()
	{
		click(logout);
	}
	
	public void alert()
	{
		alerthandle();
	}
	
	
}
