package pagepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import basepackage.Basepage;

public class Loginpage extends Basepage
{
	protected WebDriver driver;
	
	//Locators
	private final By username=By.xpath("//input[@data-testid=\"username-input\"]"); //By- class to store address
	private final By password=By.id("password");
	private final By loginbutton=By.id("login-btn");
	
	public Loginpage(WebDriver driver)
	{
		super(driver);//call constructor in parent class
	}
public void entername(String text)
{
	entertext(username,text);
}

public void enterpassword(String text)
{
	entertext(password,text);
}

public void clicklogin()
{
      click(loginbutton);
}
}
