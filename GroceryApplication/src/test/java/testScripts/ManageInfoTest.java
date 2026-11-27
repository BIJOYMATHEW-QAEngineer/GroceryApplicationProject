package testScripts;

import java.io.IOException;
import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManagePageInfo;
import utilites.ExcelUtiles;
import utilites.JSUtilites;

public class ManageInfoTest extends Base{
	@Test
	
public void verifyAbleToCreateNewPage() throws IOException, InterruptedException
{
	HomePage hp = new HomePage(driver);
	LoginPage lp = new LoginPage(driver);
	String uName = ExcelUtiles.readStringData(0, 0, "LoginData");
	String uPassword = ExcelUtiles.readStringData(0, 1, "LoginData");
	lp.enterUserName(uName);
	lp.enterUserPassword(uPassword);
	lp.signinButton();
	hp.clickOnManagePageInfo();
	
	ManagePageInfo mp=new ManagePageInfo(driver);
	mp.clickOnNewButton();
	JSUtilites js=new JSUtilites(driver);
	js.scrollDown();
	String titleName = ExcelUtiles.readStringData(0, 0, "ManageDetails");
	String description = ExcelUtiles.readStringData(0, 1, "ManageDetails");
	String page = ExcelUtiles.readStringData(0, 2, "ManageDetails");
	mp.enterTitle(titleName);
	mp.enterDescription(description);
	
	mp.enterPage(page);
	
	mp.uploadImageFile();
	//Thread.sleep(Duration.ofSeconds(2));

	js.scrollDown();
	
	mp.clickOnSaveButton();
	
	mp.verifyURL();
}
	@Test 
	public void verifyUserAbleToSearchListPages() throws IOException
	{
		HomePage hp = new HomePage(driver);
		LoginPage lp = new LoginPage(driver);
		String uName = ExcelUtiles.readStringData(0, 0, "LoginData");
		String uPassword = ExcelUtiles.readStringData(0, 1, "LoginData");
		lp.enterUserName(uName);
		lp.enterUserPassword(uPassword);
		lp.signinButton();
		hp.clickOnManagePageInfo();
		
		ManagePageInfo mp=new ManagePageInfo(driver);
		mp.clickOnSearchButton();
		String searchName = ExcelUtiles.readStringData(0, 0, "ManageDetails");
		
		mp.enterSerachTitleName(searchName);
		mp.clickOnSearch();
		String actual=mp.firstCellDetails();
		String expected="BijoyTestData";
		Assert.assertEquals(actual, expected,Constant.VERIFYLISTPAGEDETAILS);
	}

}
