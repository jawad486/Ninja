package com.ninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "input-email")
	private WebElement email;

	@FindBy(id = "input-password")
	private WebElement password;
	
	

	@FindBy(xpath = "//*[@id=\"content\"]/div/div[2]/div/form/input")
	private WebElement loginButton;
	
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	private WebElement emailPasswordNotMatchError;
	
	
	public boolean getEmailAndPasswordMatchDisplayed() {
	boolean errorText =emailPasswordNotMatchError.isDisplayed();
		return errorText;
	}

	public void enterEmail(String emailText) {
		email.sendKeys(emailText);
	}

	public void enterPasswrod(String passwordText) {
		password.sendKeys(passwordText);
	}

	public AccountPage clickOnLoginButton() {
		
		loginButton.click();
		return new AccountPage(driver);
	}
	
	public AccountPage enterEmailPasswordClickLoginButton(String emailText,String passwordText) {
		email.sendKeys(emailText);
		password.sendKeys(passwordText);
		loginButton.click();
		return new AccountPage(driver);
		
	}

}
