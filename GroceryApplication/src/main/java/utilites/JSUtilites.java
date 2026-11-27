package utilites;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class JSUtilites {
	
	  public WebDriver driver;

	    public JSUtilites(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void scrollDown() {

	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        js.executeScript("window.scrollBy(0,1000)");
	    }
}