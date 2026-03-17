package basepackage;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Basetest {

	public WebDriver driver;
	
	
	@BeforeMethod
	public void setup()
	{
		driver= LaunchBrowser.homepage();
		driver.get("https://www.qaplayground.com/bank");
	}
	
	/*@AfterMethod
	public void teardown()
	{
		LaunchBrowser.closepage();	
	}*/
	
	}
