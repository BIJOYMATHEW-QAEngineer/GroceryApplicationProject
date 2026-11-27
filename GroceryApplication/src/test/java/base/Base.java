package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constant.Constant;
import utilites.ScreenshotUtilites;

public class Base {
	public WebDriver driver;
	Properties pro;
	FileInputStream input;
	
	@BeforeMethod(alwaysRun=true)
	@Parameters("browsers")
	public void initialisebrowser(String browsers) throws IOException
	{
		pro=new Properties();
		input=new FileInputStream(Constant.CONFIGFILE);
		pro.load(input);
		if(browsers.equalsIgnoreCase("chrome")){
		driver=new ChromeDriver();
		}else if(browsers.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}else if(browsers.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}
		driver.get(pro.getProperty("URL"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
	}
	
@AfterMethod(alwaysRun=true)
public void closeBrowser(ITestResult itestresult) throws IOException{
	if(itestresult.getStatus()==ITestResult.FAILURE) {
		ScreenshotUtilites screenshotutility=new ScreenshotUtilites();
		screenshotutility.getScreenshot(driver, itestresult.getName());
	}
	 // driver.close();
	//driver.quit();
}
}
