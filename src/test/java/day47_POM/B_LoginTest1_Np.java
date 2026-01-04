package day47_POM;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class B_LoginTest1_Np {

	WebDriver driver;

	@BeforeClass
	public void beforeClass() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}

	@Test
	public void f() throws InterruptedException {
		
		//Logic to interacxt with the webElements based on our test case/here we need to call requirred method on that page
		A_LoginPage_Without_PageFactory lp = new A_LoginPage_Without_PageFactory(driver);
		lp.setUsername("Admin");
	//	Thread.sleep(3000);
		lp.setpassword("admin123");
	//	Thread.sleep(3000);
		lp.clickLogin();

		//Validations
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");

	}

	@AfterClass
	public void afterClass() {
		driver.quit();
	}

}
