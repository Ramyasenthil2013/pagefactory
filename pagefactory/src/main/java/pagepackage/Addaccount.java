package pagepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import basepackage.Basepage;


public class Addaccount extends Basepage{
	
	private final By addaccountbutton=By.xpath("//a[@id=\"add-account-link\"]");
	private final By name=By.id("account-name");
	private final By type=By.id("account-type");
	private final By savings=By.xpath("//span[text()=\"Savings Account\"]");
	private final By activestatus=By.id("status-active");
	private final By overdraft=By.id("enable-overdraft");
	private final By save=By.id("save-account-btn");
	private final By balance=By.id("initial-balance");
	
	public Addaccount(WebDriver driver)
	{
		super(driver);//call constructor in parent class
	}
	
	public void clickaccount()
	{
	click(addaccountbutton);	
	}

	public void accountname(String text)
	{
		entertext(name,text);
	}
	
	public void accounttype()
	{
		click(type);
		click(savings);
    }
	
	public void initialbalance(String amount)
	{
		entertext(balance,amount);
	}
	
	public void status()
	{
		click(activestatus);
	}
	
	public void enableoverdraft()
	{
		click(overdraft);
	}
	
	public void saveaccount()
	{
		click(save);
	}
}
