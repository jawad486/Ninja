package com.ninja.qa.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ninga.qa.base.Base;
import com.ninja.qa.pages.AccountSuccessPage;
import com.ninja.qa.pages.HomePage;
import com.ninja.qa.pages.RegisterPage;
import com.ninja.qa.utils.Utilities;

public class RegisterPageTest extends Base {

	public RegisterPageTest() {
		super();
	}

	public WebDriver driver;
	HomePage homePage;
	RegisterPage registerPage;
	AccountSuccessPage asPage;

	@BeforeMethod
	public void setUp() {

		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browser"));
		homePage = new HomePage(driver);
		

		registerPage = homePage.navigateTORegisterPage();

	}

	@AfterMethod
	public void tearDown() {
		driver.quit();

	}

	@Test(priority = 1)
	public void verifyRegisteringAnAccountProvidingMandatoryFields() {
	 asPage = registerPage.enterAllDetailsFOrRegistrain(dataProp.getProperty("fristName"), dataProp.getProperty("lastName"), Utilities.generateEmailWithTimeStamp(), dataProp.getProperty("telephone"), dataProp.getProperty("password"), dataProp.getProperty("password"));

		/*
		 * registerPage.enterFirstName(dataProp.getProperty("fristName"));
		 * registerPage.enterLastName(dataProp.getProperty("lastName"));
		 * registerPage.enterEmail(Utilities.generateEmailWithTimeStamp());
		 * registerPage.enterTelephoneNo(dataProp.getProperty("telephone"));
		 * registerPage.enterPassword(dataProp.getProperty("password"));
		 * registerPage.enterConfirPassword(dataProp.getProperty("password"));
		 * registerPage.selectPrivacyPolicy();
		 * asPage=registerPage.clickContinueButton();
		 */
		
		
		String actualSuccessHeading = asPage.getAccountSuccessCreatedMsg();
		String ExpectedSuccessHeading = dataProp.getProperty("successEmailCreatedMsg");

		Assert.assertEquals(actualSuccessHeading, ExpectedSuccessHeading, "account sucess page not displayed");

		//registerPage.clickOnContinueAccount();

	}

	@Test(priority = 2)
	public void verifyRegisteringAnAccountWithAllFields() {
		 asPage = registerPage.enterAllDetailsFOrRegistrain(dataProp.getProperty("fristName"), dataProp.getProperty("lastName"), Utilities.generateEmailWithTimeStamp(), dataProp.getProperty("telephone"),
				 dataProp.getProperty("password"), dataProp.getProperty("password"));
		 
		 
		 
		 
		
		
		
		String actualSuccessHeading = asPage.getAccountSuccessCreatedMsg();
		String ExpectedSuccessHeading = dataProp.getProperty("successEmailCreatedMsg");

		Assert.assertEquals(actualSuccessHeading, ExpectedSuccessHeading, "account sucess page not displayed");

		registerPage.clickOnContinueAccount();// change the locator register page

	}

	@Test(priority = 3)
	public void VerifyRegisteringAccountProvidingExistingAccountDetails() {
		 asPage = registerPage.enterAllDetailsFOrRegistrain(dataProp.getProperty("fristName"),
				 dataProp.getProperty("lastName"), prop.getProperty("email"), 
				 dataProp.getProperty("telephone"), 
				 dataProp.getProperty("password"), dataProp.getProperty("password"));

		
		String actualSuccessHeading = registerPage.getAllReadyExistEmail();
		String ExpectedSuccessHeading = dataProp.getProperty("emailAlreadyExistMsg");

		Assert.assertEquals(actualSuccessHeading, ExpectedSuccessHeading, "Created message not showed");

	}

	@Test(priority = 4)
	public void VerifyRegisteringAccountProvidingNoDetails() {
		asPage =registerPage.clickContinueButton();
		// privacy field+
		String actualPrivacyErrorMsg = registerPage.getPrivacyPolicyWarninText();

		String ExpectedPrivacyErrorMsg = dataProp.getProperty("privacyAgreeErrorMsg");
		Assert.assertEquals(actualPrivacyErrorMsg, ExpectedPrivacyErrorMsg, " Privacy Warning: not displayed");

		// first name
		String actualFirstNameErrorMsg = registerPage.getFirstNameWarnText();
		String ExpectedFirstNameErrorMsg = dataProp.getProperty("firstNameErrorMsg");

		Assert.assertEquals(actualFirstNameErrorMsg, ExpectedFirstNameErrorMsg,
				" first name field warning : not displayed");

		// last name
		String actualLastNameErrorMsg = registerPage.getLastNameWarnText();
		String ExpectedLastNameErrorMsg = dataProp.getProperty("lastNameErrorMsg");

		Assert.assertEquals(actualLastNameErrorMsg, ExpectedLastNameErrorMsg,
				" Last name field warning: not displayed");

		// Email
		String actualEmailErrorMsg = registerPage.getEmailNotAppearWarnText();
		String ExpectedEmailErrorMsg = dataProp.getProperty("emailNotAppearErrorMsg");

		Assert.assertEquals(actualEmailErrorMsg, ExpectedEmailErrorMsg, " Email waring Msg: not displayed");

		// telephone
		String actualTelephoneErrorMsg = registerPage.getTelephoneWarnText();
		String ExpectedTelePhoneErrorMsg = dataProp.getProperty("telephoneErrorMsg");

		Assert.assertEquals(actualTelephoneErrorMsg, ExpectedTelePhoneErrorMsg, " Telephone warning: not displayed");

		// password
		String actualPasswdErrorMsg = registerPage.getPasswordLengthWarnText();

		String ExpectedPasswdErrorMsg = dataProp.getProperty("passwordLengthErrorMsg");

		Assert.assertEquals(actualPasswdErrorMsg, ExpectedPasswdErrorMsg, " password waring: not displayed");

	}
}
