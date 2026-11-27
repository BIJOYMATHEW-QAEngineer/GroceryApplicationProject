package testScripts;

import java.io.IOException;
import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import constant.Constant;
import pages.AdminUserInfoPage;
import pages.HomePage;
import pages.LoginPage;
import utilites.ExcelUtiles;
import utilites.RandomDataUtitiles;

public class AdminUserInfoTest extends Base {
	//LoginPage lp;
	HomePage hp;
	AdminUserInfoPage ip;
	@Test(description="user is able to create new user ")
	public void verifyWetherAbleToCreateNewUser() throws IOException, InterruptedException {
		
		LoginPage lp = new LoginPage(driver);
		String uName = ExcelUtiles.readStringData(0, 0, "LoginData");
		String uPassword = ExcelUtiles.readStringData(0, 1, "LoginData");
		lp.enterUserName(uName).enterUserPassword(uPassword);
		hp=lp.signinButton();
		//AdminUserInfoPage ip =new AdminUserInfoPage(driver);
		
         ip=  hp.clickOnAdminUserInfoLink();
		ip.adminUsernewLink();

		String username = ExcelUtiles.readStringData(0, 0, "AdminUserData");
		String userpassword = ExcelUtiles.readStringData(0, 1, "AdminUserData");

	//	RandomDataUtitiles rd=new RandomDataUtitiles();
	//	String username=rd.generateRandomUserName();
	//	String userpassword=rd.generateRandomPassword();
		ip.userNameText(username).userPasswordText(userpassword).userTypeDropdown().saveButton();

		boolean createAlert = ip.verifyWetherUserCreatedSuccessfully();
		Assert.assertTrue(createAlert,Constant.FAILEDTOCREATEUSER);

	}

	@Test(description="user is able to search new users")
	public void verifyWetherAbleToUserSearch() throws IOException {
		LoginPage lp = new LoginPage(driver);
		//HomePage hp=new HomePage(driver);
		String uName = ExcelUtiles.readStringData(0, 0, "LoginData");
		String uPassword = ExcelUtiles.readStringData(0, 1, "LoginData");
		lp.enterUserName(uName).enterUserPassword(uPassword);
		hp=lp.signinButton();
		//AdminUserInfoPage ip =new AdminUserInfoPage(driver);
		ip=hp.clickOnAdminUserInfoLink();

		String usname = ExcelUtiles.readStringData(0, 0, "UserSearchData");
		ip.UserSearchLink().userSearchField(usname).userSearchDropDown().userSearchButton();
		
		
		String actual=ip.firstRowTableData();
		String expected="Bijoy";
		Assert.assertEquals(actual, expected,Constant.FAILEDTOGETUSERDETAIL);

	}

}
