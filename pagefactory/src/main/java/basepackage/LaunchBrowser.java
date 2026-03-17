package basepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser {
	
 static WebDriver driver;
 
 
	
 public static WebDriver homepage()
 {
	 if(driver==null)
	 {
	 driver=new ChromeDriver();
	 driver.manage().window().maximize();
     }
	 return driver;
 } 
 
 
 public static void closepage()
 {
	 if(driver!=null) 
	 driver.quit();
	 driver=null;
 }
 
}
