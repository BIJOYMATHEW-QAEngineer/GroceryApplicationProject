package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilites.WaitUtiles;

public class HomePage {

	public WebDriver driver;
	WaitUtiles wait=new WaitUtiles();
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath="//button[@type='submit']")WebElement signInButton;
	@FindBy(xpath="//a[@data-toggle='dropdown']")WebElement adminLink;
	@FindBy(linkText="Logout")WebElement logoutButton;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin'and @class='small-box-footer']")WebElement adminInfo;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-deliveryboy']")WebElement manageDeliveryBoyInfo;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-page' and @class='small-box-footer']")WebElement managePageInfo;
	
	
	
	public HomePage clickOnAdminLink()
	{
		adminLink.click();
		return this;
	}
	
	public LoginPage clickOnLogoutButton()
	{
		logoutButton.click();
		return new LoginPage(driver);
	}
	public AdminUserInfoPage clickOnAdminUserInfoLink()
	{
		wait.waitUntilElementToBeClickable(driver, adminInfo);
		adminInfo.click();
	 return new AdminUserInfoPage(driver);
	}
	
	public ManageDeliveryBoyPageInfo clickOnManageDeliveryBoyInfo()
	{
		manageDeliveryBoyInfo.click();
		return new ManageDeliveryBoyPageInfo(driver);
		
	}
	
	public ManageDeliveryBoyPageInfo clickOnManagePageInfo()
	{
		managePageInfo.click();
		return new ManageDeliveryBoyPageInfo(driver);
	}
}
