package pagepackage;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import basepackage.Basepage;

public class Accountfilter extends Basepage {
By account=By.id("nav-accounts");
 By type=By.id("filter-type");
 By savings=By.xpath("//span[text()=\"Savings\"]");
 By sort=By.id("sort-by");
 By balance=By.xpath("//span[text()=\"Balance\"]");
 By search=By.id("search-input");
 By filter=By.xpath("//button[text()=\"Reset Filters\"]");
  
 public Accountfilter(WebDriver driver)
	{
		super(driver);//call constructor in parent class
	}
 
 public void Account()
 {
	 click(account);
 }
 
 public void AccountType()
 {
	 click(type);
	 click(savings);
 }
 
 public void SortAccount()
 {
	 click(sort);
	 click(balance);
 }
 
 public void SearchAccount(String text)
 {
	 entertext(search,text);
 }
 
 public void Reset()
 {
	 click(filter);
 }
 
 public void Snapshot() throws IOException
 {
	 screenshot();
 }
}
