package com.ninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	WebDriver driver;

	public RegisterPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//===========test 4 with empty field error
	
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]")
	private WebElement privacyPolicyMsg ;
	
	public String getPrivacyPolicyWarninText() {
		return privacyPolicyMsg.getText();
	}
	
	
	@FindBy(xpath="//div[contains(text(),'First Name must be between 1 and 32 characters!')]")
	private WebElement firstNameWaring ;
	
	public String getFirstNameWarnText () {
		return firstNameWaring.getText();
	}
	
	@FindBy(xpath="//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")
	private WebElement lastNameWaring ;
	public String getLastNameWarnText() {
		return  lastNameWaring.getText();
	}
	
	@FindBy(xpath="//div[contains(text(),'E-Mail Address does not appear to be valid!')]")
	private WebElement emailNotAppear ;
	public String getEmailNotAppearWarnText() {
		return emailNotAppear.getText();
	}
	
	@FindBy(xpath="//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
	private WebElement telephoneWarning  ;
	public String  getTelephoneWarnText () {
		return telephoneWarning.getText(); 
	}
	@FindBy(xpath="//div[contains(text(),'Password must be between 4 and 20 characters!')]")
	private WebElement passwordLengthWarngin ;
	
	public String getPasswordLengthWarnText() {
		return passwordLengthWarngin.getText();
	}
	
	
	//=========================
	
	@FindBy (xpath=("//span[normalize-space()='My Account']"))
	private WebElement accountContinueButton;

	@FindBy(id = "input-firstname")
	private WebElement firstName;

	@FindBy(id = "input-lastname")
	private WebElement lastName;

	@FindBy(id = "input-email")
	private WebElement emailField;

	@FindBy(id = "input-telephone")
	private WebElement telephoneField;

	@FindBy(id = "input-password")
	private WebElement passwordField;

	@FindBy(id = "input-confirm")
	private WebElement confirmPasswordField;

	@FindBy(xpath = "//*[@id=\"content\"]/form/fieldset[3]/div/div/label[1]/input")
	private WebElement newsLetter;

	@FindBy(xpath = "//*[@id=\"content\"]/form/div/div/input[1]")
	private WebElement privacyPolicy;

	@FindBy(xpath = "//*[@id=\"content\"]/form/div/div/input[2]")
	private WebElement continueButton;
	
	/*@FindBy(xpath=("//*[@id=\"content\"]/h1"))
	private WebElement successEmailCreatedMsg;*/
	
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	private WebElement allreadyEmailExist;
	
	public String getAllReadyExistEmail() {
		return allreadyEmailExist.getText();
	}
	
	
	
	/*
	 * public String getSuccessEmailCreated() { String
	 * text=successEmailCreatedMsg.getText(); return text; }
	 */

	
	/*
	 * public void enterFirstName(String fName) { firstName.clear();
	 * firstName.sendKeys(fName); }
	 * 
	 * public void enterLastName(String lName) { lastName.clear();
	 * lastName.sendKeys(lName); }
	 * 
	 * public void enterEmail(String email) { emailField.clear();
	 * emailField.sendKeys(email); }
	 * 
	 * public void enterTelephoneNo(String teleNo) { telephoneField.clear();
	 * telephoneField.sendKeys(teleNo); }
	 * 
	 * public void enterPassword(String pass) { passwordField.clear();
	 * passwordField.sendKeys(pass); }
	 * 
	 * public void enterConfirPassword(String confrimPass) {
	 * confirmPasswordField.clear(); confirmPasswordField.sendKeys(confrimPass); }
	 * 
	 * public void selectNewLetterBox() { newsLetter.click(); }
	 * 
	 * public void selectPrivacyPolicy() { privacyPolicy.click(); }
	 */ 
	 public AccountSuccessPage clickContinueButton() { 
	  continueButton.click();
	 return new AccountSuccessPage(driver);
	  
	 }
	public void clickOnContinueAccount() 
	{ accountContinueButton.click(); }
	 
	 
	
	public AccountSuccessPage enterAllDetailsFOrRegistrain(String fName,String lName,String email,String tele,String pass,String confPass) {
		firstName.sendKeys(fName); 
	  
	 lastName.clear();
	 lastName.sendKeys(lName);
	  
	 
 emailField.clear();
	  emailField.sendKeys(email); 
	 
	 telephoneField.clear();
	  telephoneField.sendKeys(tele); 
	 
	 passwordField.clear();
	  passwordField.sendKeys(pass); 
	 
	 
	 confirmPasswordField.clear(); 
	 confirmPasswordField.sendKeys(confPass); 
	 
	  newsLetter.click();
	 
	privacyPolicy.click();
	 continueButton.click();
	  return new AccountSuccessPage(driver);
	}

}
