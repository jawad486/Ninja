package com.ninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;

	public HomePage(WebDriver driver) {
	this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	//======================================================
	@FindBy(xpath="//input[@placeholder='Search']")
	private WebElement searchField;
	
	public void enterTextInSearhField(String searchText) {
		searchField.clear();
		searchField.sendKeys(searchText);
	}
	
	
	@FindBy(xpath="//button[@class='btn btn-default btn-lg']")
	private WebElement  searchButton ;
	
	public SearchPage clickOnSearchButton() {
		searchButton.click();
		return new SearchPage (driver);
	}
	
	
	
	//==========================================

	@FindBy(linkText = "My Account")
	private WebElement myAccountDropMenu;

	@FindBy(linkText = "Register")
	private WebElement registerLink;

	@FindBy(linkText = "Login")
	private WebElement loginLink;
	
	
	public LoginPage navigateTOloginPage() {
		myAccountDropMenu.click();
		loginLink.click();
		return new LoginPage(driver);
		
	}
	
	
	public RegisterPage navigateTORegisterPage() {
		myAccountDropMenu.click();
		registerLink.click();
		return new RegisterPage(driver);
	}
	
	/*
	 * public RegisterPage clickOnRegisterLink() { registerLink.click(); return new
	 * RegisterPage(driver); }
	 */
	/*
	 * public void clickOnAccountDropLink() { myAccountDropMenu.click();
	 * 
	 * } public LoginPage clickOnLoginLink() { loginLink.click(); return new
	 * LoginPage(driver); }
	 */

}
