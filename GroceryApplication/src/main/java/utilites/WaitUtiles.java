package utilites;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtiles {
	
	public static int EXPLICITWAIT=5;

	public void waitUntilElementToBeClickable(WebDriver driver, WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));

		wait.until(ExpectedConditions.elementToBeClickable(element)); }
	
	public void waitUntilalertIsPresent(WebDriver driver, WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));

		wait.until(ExpectedConditions.alertIsPresent()); }
	

	public void waitUntilelementToBeSelected(WebDriver driver, WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));

		wait.until(ExpectedConditions.elementToBeSelected(element)); }
	
	public void waitUntilvisibilityOfAllElements(WebDriver driver, WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));

		wait.until(ExpectedConditions.visibilityOfAllElements(element)); }
	
	
	public void waitUntilvisibilityOf(WebDriver driver, WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));

		wait.until(ExpectedConditions.visibilityOf(element)); }
	
	
	public void waitUntilinvisibilityOf(WebDriver driver, WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));

		wait.until(ExpectedConditions.invisibilityOf(element)); }
	
	

	public void waitUntilinvisibilityOfAllElements(WebDriver driver, WebElement elementList) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));

		wait.until(ExpectedConditions.invisibilityOfAllElements(elementList)); }
	

	
	public void waitUntilnumberOfWindowsToBe(WebDriver driver, WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));

		wait.until(ExpectedConditions.numberOfWindowsToBe(2)); }
	

	public void waitUntilframeToBeAvailableAndSwitchToIt(WebDriver driver, WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));

		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element)); }
	

	public void waitUntilstalenessOf(WebDriver driver, WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));

		wait.until(ExpectedConditions.stalenessOf(element)); }
	
	
	
}
