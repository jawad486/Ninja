package com.ninja.qa.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ninga.qa.base.Base;
import com.ninja.qa.pages.HomePage;
import com.ninja.qa.pages.SearchPage;

public class SearchPageTest extends Base {
	SearchPage searchPage;
	HomePage homePage;
	public WebDriver driver;

	
	public SearchPageTest() {
		super();
	}
	
	@BeforeMethod
	public void setUp() {
		driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browser"));
		homePage=new HomePage(driver);

	}

	
	  @AfterMethod public void tearDown() { driver.quit(); }
	 

	@Test(priority = 1)
	public void VerifySearchingWithExistingProductName() {
		
		searchPage =new SearchPage(driver);
		
		homePage.enterTextInSearhField(dataProp.getProperty("validProduct"));
		searchPage=homePage.clickOnSearchButton();
		String actualProductText=searchPage.getSearchPrdouctText();
		String expectedProductText=dataProp.getProperty("validProduct");
		
		Assert.assertEquals(actualProductText, expectedProductText," search product not diplayed");

		
	}

	@Test(priority = 2)
	public void VerifySearchingWithNonExistingProductName() {
		
		searchPage =new SearchPage(driver);
		homePage.enterTextInSearhField(dataProp.getProperty("invalidProduct"));
		searchPage=	homePage.clickOnSearchButton();
		String actualProductText=searchPage.getInvalidSearchPrdouctText();
		String expectedProductText=dataProp.getProperty("productNotFoundErrorMsg");
		
		Assert.assertEquals(actualProductText, expectedProductText," search product text displayed");

		

	}

	@Test(priority = 3)
	public void VerifySearchingWithOutProductName() {

		searchPage =new SearchPage(driver);
		
		searchPage=homePage.clickOnSearchButton();
		String actualProductText=searchPage.getInvalidSearchPrdouctText();
		String expectedProductText=dataProp.getProperty("productNotFoundErrorMsg");
		
		Assert.assertEquals(actualProductText, expectedProductText," search product text displayed");

	}
}
