package day47_POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class C_LoginPage_With_PageFactory {

	WebDriver driver;

	// Constructor to initialize the WebDriver
	public C_LoginPage_With_PageFactory(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Locators
	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement txt_username;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement txt_password;

	@FindBy(xpath = "//button[normalize-space()='Login']")
	WebElement loginbtn;

	// Action Methods: Methods to interact with the elements
	public void setUsername(String username) {
		txt_username.sendKeys(username);
	}

	public void setpassword(String password) {
		txt_password.sendKeys(password);
	}

	public void clickLogin() {
		loginbtn.click();
	}

}
