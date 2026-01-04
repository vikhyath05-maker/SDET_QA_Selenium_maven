package day47_POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class A_LoginPage_Without_PageFactory {

	WebDriver driver;

	// Constructor to initialize the WebDriver
	public A_LoginPage_Without_PageFactory(WebDriver driver) {
		this.driver = driver;
	}

	// Locators
	By txt_username_loc = By.xpath("//input[@placeholder='Username']");
	By txt_password_loc = By.xpath("//input[@placeholder='Password']");
	By btn_login = By.xpath("//button[normalize-space()='Login']");

	// Action Methods: Methods to interact with the elements

	public void setUsername(String username) {
		driver.findElement(txt_username_loc).sendKeys(username);
	}

	public void setpassword(String password) {
		driver.findElement(txt_password_loc).sendKeys(password);
	}

	public void clickLogin() {
		driver.findElement(btn_login).click();;
	}

}
