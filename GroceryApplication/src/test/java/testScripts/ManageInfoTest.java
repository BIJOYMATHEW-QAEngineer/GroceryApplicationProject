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

public class ManageInfoTest extends Base {
	HomePage hp;
	ManagePageInfo mp;

	@Test

	public void verifyAbleToCreateNewPage() throws IOException, InterruptedException {

		LoginPage lp = new LoginPage(driver);
		String uName = ExcelUtiles.readStringData(0, 0, "LoginData");
		String uPassword = ExcelUtiles.readStringData(0, 1, "LoginData");
		lp.enterUserName(uName).enterUserPassword(uPassword);
		hp = lp.signinButton();
		mp = hp.clickOnManagePageInfo();

		mp.clickOnNewButton();
		JSUtilites js = new JSUtilites(driver);
		js.scrollDown();
		String titleName = ExcelUtiles.readStringData(0, 0, "ManageDetails");
		String description = ExcelUtiles.readStringData(0, 1, "ManageDetails");
		String page = ExcelUtiles.readStringData(0, 2, "ManageDetails");
		mp.enterTitle(titleName).enterDescription(description).enterPage(page);

		mp.uploadImageFile();
		// Thread.sleep(Duration.ofSeconds(2));

		js.scrollDown();

		mp.clickOnSaveButton();

		mp.verifyURL();
	}

	@Test
	public void verifyUserAbleToSearchListPages() throws IOException {

		LoginPage lp = new LoginPage(driver);
		String uName = ExcelUtiles.readStringData(0, 0, "LoginData");
		String uPassword = ExcelUtiles.readStringData(0, 1, "LoginData");
		lp.enterUserName(uName).enterUserPassword(uPassword);
		hp = lp.signinButton();
		mp = hp.clickOnManagePageInfo();

		mp.clickOnSearchButton();
		String searchName = ExcelUtiles.readStringData(0, 0, "ManageDetails");

		mp.enterSerachTitleName(searchName).clickOnSearch();
		String actual = mp.firstCellDetails();
		String expected = "BijoyTestData";
		Assert.assertEquals(actual, expected, Constant.VERIFYLISTPAGEDETAILS);
	}

}
