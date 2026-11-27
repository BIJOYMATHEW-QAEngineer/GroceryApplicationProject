package testScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import utilites.ExcelUtiles;

public class HomepageLogoutTest extends Base{
	HomePage hp;
	@Test(description="user is able to logout scuccessfully")
	
	public void verifyWhetherUserLogoutSuccessfully() throws IOException
	{
	
		LoginPage lp=new LoginPage(driver);
		String uName=ExcelUtiles.readStringData(0, 0, "LoginData");
		String uPassword=ExcelUtiles.readStringData(0, 1, "LoginData");
		lp.enterUserName(uName).enterUserPassword(uPassword);
		hp=lp.signinButton();
	
		hp.clickOnAdminLink();
		lp=hp.clickOnLogoutButton();
		String actual=lp.verifyWetherLoginTextIsDisplayed();
		String expected="7rmart supermarket";
		Assert.assertEquals (actual, expected,Constant.VERIFYUSERLOGOUTMESSAGE);
	}
	
}
