package basepackage;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Basepage extends LaunchBrowser {
	 protected WebDriver driver;
	private WebDriverWait wait;  
	
	public Basepage(WebDriver driver)//Constructor
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	}

	public WebElement explicitwait(By locator)//Accepts By objects(by.id)
	{
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	public void click(By locator)
	{
		explicitwait(locator).click();
	}
	
	public void entertext(By locator,String text)
	{
		explicitwait(locator).sendKeys(text);
	}
	
	public void screenshot() throws IOException
	{

	 TakesScreenshot ts = (TakesScreenshot) driver;
     File source = ts.getScreenshotAs(OutputType.FILE);
     
     // Use the test name and timestamp for the filename
     String timestamp = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date());
     File destination = new File("D:\\automation\\" + "FilterAccount_" + timestamp + ".png");
     
     FileUtils.copyFile(source, destination);
     System.out.println("Screenshot saved: " + destination.getAbsolutePath());
	}
	
	public void alerthandle()
	{
		Alert alert=driver.switchTo().alert();
		alert.accept();
	}
    
}
