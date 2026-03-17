package testpackage;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import basepackage.Basetest;
import pagepackage.Accountfilter;

public class Accountfiltertest extends Basetest{
	
	@Test
	public void FilterAccount() throws IOException
	{
		Accountfilter filter=new Accountfilter(driver);
		filter.Account();
		filter.AccountType();
		filter.SortAccount();
		filter.SearchAccount("savings");
		filter.Reset();
       filter.Snapshot();	        
	}

}
