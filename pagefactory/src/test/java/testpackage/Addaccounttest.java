package testpackage;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import basepackage.Basetest;
import pagepackage.Addaccount;

public class Addaccounttest extends  Basetest {

	@DataProvider(name="account")
	public Object[][] getdata()
	{
		return new Object[][]
				{
			{"Account1","1000"},
			{"Account2","12000"},
			{"Account3","20000"},
	};
	}
	@Test(dataProvider="account")
	public void add(String Account,String balance)
	{
	Addaccount account = new Addaccount(driver);
	account.clickaccount();
	account.accountname(Account);
	account.accounttype();
	account.initialbalance(balance);
	account.status();
	account.enableoverdraft();
	account.saveaccount();
	
	String currenturl=driver.getCurrentUrl();
    String expectedurl="https://www.qaplayground.com/bank/accounts?action=add";
	Assert.assertEquals(currenturl,expectedurl,"Webpage is not loaded");
	System.out.println("Account Added Successfully");
	}
	

}
