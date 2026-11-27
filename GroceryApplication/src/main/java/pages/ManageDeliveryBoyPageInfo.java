package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageDeliveryBoyPageInfo {

public WebDriver driver;
	
	public ManageDeliveryBoyPageInfo(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(linkText="New")WebElement newLink;
	@FindBy(id="name")WebElement dName;
	@FindBy(id="email")WebElement dEmail;
	@FindBy(id="phone")WebElement dPhoneNumber;
	@FindBy(id="address")WebElement dAddress;
	@FindBy(id="username")WebElement dUserName;
	@FindBy(id="password")WebElement dPassword;
	@FindBy(xpath="//button[@name='create']")WebElement dSave;
	@FindBy(xpath="//div[contains(@class,'alert-success')]")WebElement dAlertDisplay;
	@FindBy(linkText="Search")WebElement dSearchLink;
	@FindBy(id="un")WebElement sName;
	@FindBy(id="ut")WebElement sEmailID;
	@FindBy(id="ph")WebElement sPhonenumber;
	@FindBy(xpath="//button[@name='Search']")WebElement sSearchButton;
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]")WebElement firstCell;
	
	public ManageDeliveryBoyPageInfo clickOnListDeliveryBoyNewLink()
	{
		newLink.click();
		return this;
	}
	
	public ManageDeliveryBoyPageInfo enterName(String name)
	{
		dName.sendKeys(name);
		return this;
	}
	public ManageDeliveryBoyPageInfo enterEmailID(String emailID)
	{
		dEmail.sendKeys(emailID);
		return this;
	}
	public ManageDeliveryBoyPageInfo enterPhoneNumber(String phonenumber)
	{
		dPhoneNumber.sendKeys(phonenumber);
		return this;
	}
	public ManageDeliveryBoyPageInfo enterAddress(String address)
	{
		dAddress.sendKeys(address);
		return this;
	}
	public ManageDeliveryBoyPageInfo enterUserName(String usName)
	{
		dUserName.sendKeys(usName);
		return this;
	}
	public ManageDeliveryBoyPageInfo enterPassword(String usPassword)
	{
		dPassword.sendKeys(usPassword);
		return this;
	}
	public ManageDeliveryBoyPageInfo clickOnSaveButton()
	{
		dSave.click();
		return this;
	}
	
	public boolean verifyWetherDeliveryBoyDetailsCreatedSuccessfully()
	{
		return dAlertDisplay.isDisplayed();
	}

	public ManageDeliveryBoyPageInfo clickOnSearchLink()
	{
		dSearchLink.click();
		return this;
	}
	
	public ManageDeliveryBoyPageInfo enterSearchName(String name)
	{
		sName.sendKeys(name);
		return this;
	}
	
	public ManageDeliveryBoyPageInfo enterSearchEmail(String emailID)
	{
		sEmailID.sendKeys(emailID);
		return this;
	}

	public ManageDeliveryBoyPageInfo enterSearchPonenumber(String phoneNumber)
	{
		sPhonenumber.sendKeys(phoneNumber);
		return this;
	}
	public ManageDeliveryBoyPageInfo clickOnSearchButton()
	{
		sSearchButton.click();
		return this;
	}
	
	public String firstCellData()
	{
		return firstCell.getText();
	}
	
	
}
