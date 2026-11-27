package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilites.PageUtiles;
import utilites.WaitUtiles;

public class AdminUserInfoPage {

	public WebDriver driver;
	WaitUtiles wait=new WaitUtiles();
	PageUtiles pUtiles=new PageUtiles();
	
	public AdminUserInfoPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(linkText="New")WebElement newLink;
	@FindBy(id="username")WebElement userName;
	@FindBy(id="password")WebElement userPassword;
	@FindBy(id="user_type")WebElement userType;
	@FindBy(xpath="//button[@name='Create']")WebElement savebutton;
	@FindBy(xpath="//div[contains(@class,'alert-success')]")WebElement alertText;
	@FindBy(linkText="Search")WebElement userSearch;
	@FindBy(id="un")WebElement usName;
	@FindBy(id="ut")WebElement userSearchType;
	@FindBy(xpath="//button[@name='Search']") WebElement SearchButton;
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']//tbody/tr[1]/td[1]")WebElement firstRowDetails;
	
	
	
	public AdminUserInfoPage adminUsernewLink()
	{
		newLink.click();
		return this;
	}
	
	public AdminUserInfoPage userNameText(String AdminUserData)
	{
		userName.sendKeys(AdminUserData);
		return this;
	}
	
	public AdminUserInfoPage userPasswordText(String AdminUserData)
	{
		userPassword.sendKeys(AdminUserData);
		return this;
	}
	
	public AdminUserInfoPage userTypeDropdown()
	{
		pUtiles.selectDropdownWithText(userType,"Staff");
		return this;
	
	}
	
	public AdminUserInfoPage saveButton()
	{
		savebutton.click();
		return this;
	}

public boolean verifyWetherUserCreatedSuccessfully()
{
	return alertText.isDisplayed();
}

public AdminUserInfoPage UserSearchLink()
{
	userSearch.click();
	return this;
}

public AdminUserInfoPage userSearchField(String usname)
{
	usName.sendKeys(usname);
	return this;
}

public AdminUserInfoPage userSearchDropDown()
{
	pUtiles.selectDropdownWithText(userSearchType, "Staff");
	return this;
}

public AdminUserInfoPage userSearchButton()
{
	SearchButton.click();
	return this;
}

public String firstRowTableData()
{
	return firstRowDetails.getText();
}

}
