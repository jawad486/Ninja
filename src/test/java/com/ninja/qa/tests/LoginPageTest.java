package com.ninja.qa.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.ninga.qa.base.Base;
import com.ninja.qa.pages.AccountPage;
import com.ninja.qa.pages.HomePage;
import com.ninja.qa.pages.LoginPage;
import com.ninja.qa.utils.Utilities;

public class LoginPageTest extends Base {
	AccountPage accountPage;
	LoginPage loginPage;
	HomePage homePage;
public 	WebDriver driver;

	public LoginPageTest() {
		super();
	}

	@BeforeMethod
	public void setUp() {

		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browser"));
		homePage = new HomePage(driver);
		//homePage.clickOnAccountDropLink();
		//loginPage = homePage.clickOnLoginLink();
	   loginPage=homePage.navigateTOloginPage();
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@Test(priority = 1, dataProvider = "validCredtSupplier")
	public void verifyLoginWithVaildcredit(String email, String password) {

		accountPage=	loginPage.enterEmailPasswordClickLoginButton(email, password);
		/*
		 * loginPage.enterEmail(email);
		 * 
		 * loginPage.enterPasswrod(password); accountPage=
		 * loginPage.clickOnLoginButton();
		 */

		
		Assert.assertTrue(accountPage.getDisplayedStatusOFAccountINfo());

	}

	@DataProvider(name = "validCredtSupplier")
	public Object[][] supplyTestData() {
		Object[][] data = Utilities.getTestDataFromExcel("Login");
		return data;

	}

	@Test(priority = 2)
	public void verifyLoginWithInvalidCredt() {
		
	accountPage=	loginPage.enterEmailPasswordClickLoginButton(Utilities.generateEmailWithTimeStamp(), dataProp.getProperty("invalidPassword"));

		/*
		 * loginPage.enterEmail(Utilities.generateEmailWithTimeStamp());
		 * 
		 * loginPage.enterPasswrod(dataProp.getProperty("invalidPassword"));
		 * loginPage.clickOnLoginButton();
		 */

		Assert.assertTrue(loginPage.getEmailAndPasswordMatchDisplayed());

	}

	@Test(priority = 3)
	public void verifyLoginWithInvalidEmailAndValidPassowrd() {
		
		accountPage=loginPage.enterEmailPasswordClickLoginButton(Utilities.generateEmailWithTimeStamp(),prop.getProperty("password"));

		/*
		 * loginPage.enterEmail(Utilities.generateEmailWithTimeStamp());
		 * 
		 * loginPage.enterPasswrod(prop.getProperty("password"));
		 * loginPage.clickOnLoginButton();
		 */
		Assert.assertTrue(loginPage.getEmailAndPasswordMatchDisplayed());

	}

	@Test(priority = 4)
	public void verifyLoginWithValidEmailAndInvalidPassowrd() {
		accountPage=loginPage.enterEmailPasswordClickLoginButton(prop.getProperty("email"),dataProp.getProperty("invalidPassword"));

		/*
		 * loginPage.enterEmail(prop.getProperty("email"));
		 * 
		 * loginPage.enterPasswrod(dataProp.getProperty("invalidPassword"));
		 * loginPage.clickOnLoginButton();
		 */

		Assert.assertTrue(loginPage.getEmailAndPasswordMatchDisplayed());

	}

	@Test(priority = 5)
	public void verifyLoginWithoutCredintails() {
		accountPage=loginPage.enterEmailPasswordClickLoginButton(" "," ");
		//loginPage.clickOnLoginButton();

		Assert.assertTrue(loginPage.getEmailAndPasswordMatchDisplayed());

	}

}
