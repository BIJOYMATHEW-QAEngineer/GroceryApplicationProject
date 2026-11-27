package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManagePageInfo {

public WebDriver driver;
	
	public ManagePageInfo(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//a[@onclick='click_button(1)']")WebElement newLink;
	@FindBy(id="title")WebElement titleText;
	@FindBy(xpath="//div[@role='textbox']")WebElement description;
	@FindBy(id="page")WebElement pageText;
	@FindBy(id="main_img")WebElement chooseFile;
	@FindBy(xpath="//button[@name='create']")WebElement saveButton;
	@FindBy(xpath="//a[@onclick='click_button(2)']")WebElement searchButton;
	@FindBy(xpath="//input[@placeholder='Title']")WebElement searchTitle;
	@FindBy(xpath="//button[@value='sr']")WebElement search;
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]")WebElement firstCellData;
	
	public ManagePageInfo clickOnNewButton()
	{
		newLink.click();
		return this;
	}
	
	public ManagePageInfo enterTitle(String titleName)
	{
		titleText.sendKeys(titleName);
		return this;
	}
	
	public ManagePageInfo enterDescription(String titleName)
	{
		description.sendKeys(titleName);
		return this;
	}
	public ManagePageInfo enterPage(String page)
	{
		pageText.sendKeys(page);
		return this;
	}
	
	public void uploadImageFile()
	{
		chooseFile.sendKeys("C:\\workspace\\GroceryApplication\\src\\test\\resources\\testImage.jpg");	
	}
	
	public ManagePageInfo clickOnSaveButton()
	{
		saveButton.click();
		return this;
	}
	
	 // Verify redirected URL
    public boolean verifyURL() {

        String actualURL = driver.getCurrentUrl();

        String expectedURL = "https://groceryapp.uniqassosiates.com/admin/page/add";

        if (actualURL.equals(expectedURL)) {

            return true;
        } else {

            return false;
        }
    }
    
    public ManagePageInfo clickOnSearchButton()
    {
    	searchButton.click();
    	return this;
    }
    
    public ManagePageInfo enterSerachTitleName(String searchName)
    {
    	searchTitle.sendKeys(searchName);
    	return this;
    }
    
    public ManagePageInfo clickOnSearch()
    {
    	search.click();
    	return this;
    }
    
    public String firstCellDetails()
    {
    	return firstCellData.getText();
    }
}
