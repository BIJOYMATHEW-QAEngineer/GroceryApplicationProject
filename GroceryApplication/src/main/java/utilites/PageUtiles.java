package utilites;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import java.io.File;
import java.io.IOException;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

//pageutiles - page helper class

public class PageUtiles {
	
	
	//Dropdown
	public void selectDropdownWithValue(WebElement element, String value) {
		Select object = new Select(element);
		object.selectByValue(value);
	}

	public void selectDropdownWithText(WebElement element, String text) {
		Select object = new Select(element);
		object.selectByVisibleText(text);
	}

	public void selectDropdownWithIndex(WebElement element, int index) {
		Select object = new Select(element);
		object.selectByIndex(index);
	}

	public String getSelectedDropdownOption(WebElement element) {
		Select object = new Select(element);
		WebElement selected = object.getFirstSelectedOption();
		return selected.getText();
	}

	public List<String> getAllDropdownOptions(WebElement element) {
		Select object = new Select(element);
		List<WebElement> options = object.getOptions();
		List<String> optionTexts = new ArrayList<>();
		for (WebElement option : options) {
			optionTexts.add(option.getText().trim());
		}
		return optionTexts;
	}

	//Mouse actions
	public void mouseHoverOnElement(WebDriver driver, WebElement element) {
		Actions actions = new Actions(driver);
		actions.moveToElement(element).perform();
	}

	public void dragAndDropElement(WebDriver driver, WebElement source, WebElement target) {
		Actions actions = new Actions(driver);
		actions.dragAndDrop(source, target).perform();
	}

	public void doubleClickOnElement(WebDriver driver, WebElement element) {
		Actions actions = new Actions(driver);
		actions.doubleClick(element).perform();
	}

	public void rightClickOnElement(WebDriver driver, WebElement element) {
		Actions actions = new Actions(driver);
		actions.contextClick(element).perform();
	}
	//JavaScript (driver needed)
	public void scrollToElement(WebDriver driver, WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
	}

	public void scrollToTop(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, 0);");
	}

	public void scrollToBottom(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}

	public void clickOnElementWithJS(WebDriver driver, WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
	}

	public void enterTextWithJS(WebDriver driver, WebElement element, String text) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].value=arguments[1];", element, text);
	}

	public void highlightElement(WebDriver driver, WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].style.border='3px solid red';", element);
	}
//Basic actions (no driver)
	public void clickOnElement(WebElement element) {
		element.click();
	}

	public void enterTextInElement(WebElement element, String text) {
		element.clear();
		element.sendKeys(text);
	}

	public String getTextFromElement(WebElement element) {
		String text = element.getText();
		return text.trim();
	}

	public String getAttributeFromElement(WebElement element, String attribute) {
		String value = element.getAttribute(attribute);
		return value;
	}

	public boolean isElementDisplayed(WebElement element) {
		try {
			return element.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isElementEnabled(WebElement element) {
		try {
			return element.isEnabled();
		} catch (Exception e) {
			return false;
		}
	}

	public void selectCheckbox(WebElement element) {
		if (!element.isSelected()) {
			element.click();
		}
	}

	public void unselectCheckbox(WebElement element) {
		if (element.isSelected()) {
			element.click();
		}
	}

	public void uploadFileWithPath(WebElement fileInput, String filePath) {
		fileInput.sendKeys(filePath);
	}
//	Alert (driver needed)
	public void acceptAlert(WebDriver driver) {
		Alert alert = driver.switchTo().alert();
		alert.accept();
	}

	public void dismissAlert(WebDriver driver) {
		Alert alert = driver.switchTo().alert();
		alert.dismiss();
	}

	public String getTextFromAlert(WebDriver driver) {
		Alert alert = driver.switchTo().alert();
		return alert.getText();
	}
	//Frame (driver needed)
	public void switchToFrameWithElement(WebDriver driver, WebElement frameElement) {
		WebDriver.TargetLocator locator = driver.switchTo();
		locator.frame(frameElement);
	}

	public void switchToFrameWithIndex(WebDriver driver, int index) {
		WebDriver.TargetLocator locator = driver.switchTo();
		locator.frame(index);
	}

	public void switchToDefaultContent(WebDriver driver) {
		WebDriver.TargetLocator locator = driver.switchTo();
		locator.defaultContent();
	}
	//Window (driver needed)
	public void switchToWindowWithTitle(WebDriver driver, String title) {
		Set<String> handles = driver.getWindowHandles();
		for (String handle : handles) {
			driver.switchTo().window(handle);
			if (driver.getTitle().contains(title)) {
				return;
			}
		}
	}

	public void switchToWindowWithUrl(WebDriver driver, String partialUrl) {
		Set<String> handles = driver.getWindowHandles();
		for (String handle : handles) {
			driver.switchTo().window(handle);
			if (driver.getCurrentUrl().contains(partialUrl)) {
				return;
			}
		}
	}

	public void switchToNewestWindow(WebDriver driver) {
		Set<String> handles = driver.getWindowHandles();
		for (String handle : handles) {
			driver.switchTo().window(handle);
		}
	}
	//Navigation (driver needed)
	public void refreshPage(WebDriver driver) {
		WebDriver.Navigation navigate = driver.navigate();
		navigate.refresh();
	}

	public void navigateBack(WebDriver driver) {
		WebDriver.Navigation navigate = driver.navigate();
		navigate.back();
	}
	//Screenshot (driver needed)
	public String takeScreenshotWithName(WebDriver driver, String fileName) {
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		File source = screenshot.getScreenshotAs(OutputType.FILE);
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		File destination = new File(System.getProperty("user.dir") + "/screenshots/"
				+ fileName + "_" + timestamp + ".png");
		try {
			destination.getParentFile().mkdirs();
			Files.copy(source.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return destination.getAbsolutePath();
	}
}
