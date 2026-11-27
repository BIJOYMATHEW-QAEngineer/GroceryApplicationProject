package testScripts;

import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageDeliveryBoyPageInfo;
import utilites.ExcelUtiles;
import utilites.JSUtilites;
import utilites.RandomDataUtitiles;

public class ManageDeliveryBoyInfoTest extends Base {
	HomePage hp;
	LoginPage lp;
	
	@Test(description="user is able to add new delivery boy")
	public void verifyAbleToAddNewDeliveryBoy() throws IOException
	{
		//HomePage hp = new HomePage(driver);
		//LoginPage lp = new LoginPage(driver);
		ManageDeliveryBoyPageInfo dp=new ManageDeliveryBoyPageInfo(driver);
		String uName = ExcelUtiles.readStringData(0, 0, "LoginData");
		String uPassword = ExcelUtiles.readStringData(0, 1, "LoginData");
		lp.enterUserName(uName).enterUserPassword(uPassword);
		hp=lp.signinButton();
		dp=hp.clickOnManageDeliveryBoyInfo();
		
		
		dp.clickOnListDeliveryBoyNewLink();
		String name = ExcelUtiles.readStringData(0, 0, "DeliveryBoyDetails");
		String emailID = ExcelUtiles.readStringData(0, 1, "DeliveryBoyDetails");
		String phonenumber = ExcelUtiles.readStringData(0, 2, "DeliveryBoyDetails");
		String address = ExcelUtiles.readStringData(0, 3, "DeliveryBoyDetails");
		String usName = ExcelUtiles.readStringData(0, 4, "DeliveryBoyDetails");
		String usPassword = ExcelUtiles.readStringData(0, 5, "DeliveryBoyDetails");
		dp.enterName(name).enterEmailID(emailID).enterPhoneNumber(phonenumber).enterAddress(address);
		//RandomDataUtitiles rd=new RandomDataUtitiles();
	//	String phonenumber=rd.generateRandomPhoneNumber();
		
		
		JSUtilites js=new JSUtilites(driver);
		js.scrollDown();
		dp.enterUserName(usName).enterPassword(usPassword).clickOnSaveButton();
		boolean displayAlert=dp.verifyWetherDeliveryBoyDetailsCreatedSuccessfully();
		Assert.assertTrue(displayAlert,Constant.VERIFYCREATEDELIVERYBOY);
		
	}
	
	@Test(description="user is able to search new delivery boy details")
	public void verifyAbleToSearchDeliveryBoyDetails() throws IOException
	{
		HomePage hp = new HomePage(driver);
		LoginPage lp = new LoginPage(driver);
		String uName = ExcelUtiles.readStringData(0, 0, "LoginData");
		String uPassword = ExcelUtiles.readStringData(0, 1, "LoginData");
		lp.enterUserName(uName);
		lp.enterUserPassword(uPassword);
		lp.signinButton();
		hp.clickOnManageDeliveryBoyInfo();
		
		ManageDeliveryBoyPageInfo dp=new ManageDeliveryBoyPageInfo(driver);
		dp.clickOnSearchLink();
		String name = ExcelUtiles.readStringData(0, 0, "DeliveryBoyDetails");
		String emailID = ExcelUtiles.readStringData(0, 1, "DeliveryBoyDetails");
		String phoneNumber = ExcelUtiles.readStringData(0, 2, "DeliveryBoyDetails");
		dp.enterSearchName(name);
		dp.enterSearchEmail(emailID);
		dp.enterSearchPonenumber(phoneNumber);
		dp.clickOnSearchButton();
		JSUtilites js=new JSUtilites(driver);
		js.scrollDown();
		String actual=dp.firstCellData();
		String expected="test";
		Assert.assertEquals(actual, expected,Constant.VERIFYGETDELIVERYBOYDETAILS);
		
	}
}
