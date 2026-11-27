package testScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.Base;
import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import utilites.ExcelUtiles;

public class LoginTest extends Base{
	
	HomePage hp;
	@Test(priority=1,description="user is login in with valid credential",groups= {"smoke"})
	public void verifyUserLoginWithValidCredentials() throws IOException
	{
	
		LoginPage lp=new LoginPage(driver);
		String uName=ExcelUtiles.readStringData(0, 0, "LoginData");
		String uPassword=ExcelUtiles.readStringData(0, 1, "LoginData");
		lp.enterUserName(uName).enterUserPassword(uPassword);
		
		hp=lp.signinButton();
		boolean dashboardDisplay=lp.verifyWetherdashBoardIsDisplayed();
		Assert.assertTrue(dashboardDisplay,Constant.VALIDCREDENTAILERROR);
	}
	
	@Test(priority=2,description="used is trying to login with invalid credential",groups= {"smoke"},retryAnalyzer=retry.Retry.class)

	public void verifyUserLoginWithInvalidCredentials() throws IOException {

		LoginPage lp = new LoginPage(driver);
		String uName = ExcelUtiles.readStringData(1, 0, "loginData");
		String uPassword = ExcelUtiles.readStringData(1, 1, "loginData");
		lp.enterUserName(uName).enterUserPassword(uPassword).signinButton();
		
		
		String actual=lp.verifyWetherLoginTextIsDisplayed();
		String expected="7rmart supermarket";
		Assert.assertEquals (actual, expected,Constant.INVALIDCREDENTAILERROR);
	}

	@Test(priority=3,description="user is trying to login with valid username and invalid password")
	public void verifyUserLoginWithValidUserName() throws IOException {

		LoginPage lp = new LoginPage(driver);
		String uName = ExcelUtiles.readStringData(2, 0, "loginData");
		String uPassword = ExcelUtiles.readStringData(2, 1, "loginData");
		lp.enterUserName(uName).enterUserPassword(uPassword).signinButton();
		
	
		String actual=lp.verifyWetherLoginTextIsDisplayed();
		String expected="7rmart supermarket";
		Assert.assertEquals (actual, expected,Constant.INVALIDPASSWORDERROR);

	}

	@Test(priority=4,description="user is trying to login with valid password and invalid username",dataProvider="LoginData")
	public void verifyUserLoginWithValidPassword(String uName,String uPassword) throws IOException {

		LoginPage lp = new LoginPage(driver);
	//	String uName = ExcelUtiles.readStringData(3, 0, "loginData");
	//	String uPassword = ExcelUtiles.readStringData(3, 1, "loginData");
		lp.enterUserName(uName).enterUserPassword(uPassword).signinButton();
		
		
		String actual=lp.verifyWetherLoginTextIsDisplayed();
		String expected="7rmart supermarket";
		Assert.assertEquals (actual, expected,Constant.INVALIDUSERNAMEERROR);
	}
	@DataProvider(name="LoginData")
	public Object[][] getdatafromDataProvider()
	{
		return new Object[][] { new Object[] {"invalid","admin"},new Object[] {"Test","admin"}};
		//return new Object[][]{{"invalidUsername","admin"},{"test1","admin"}};
	}
}
