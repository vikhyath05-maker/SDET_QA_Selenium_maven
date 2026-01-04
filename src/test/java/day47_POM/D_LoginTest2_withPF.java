package day47_POM;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class D_LoginTest2_withPF {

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
		C_LoginPage_With_PageFactory lp = new C_LoginPage_With_PageFactory(driver);
		lp.setUsername("Admin");
	//	Thread.sleep(3000);
		lp.setpassword("admin123");
	//	Thread.sleep(3000);
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
		lp.clickLogin();
		Thread.sleep(3000);
	 
		 

	}

	@AfterClass
	public void afterClass() {
		driver.quit();
	}

}
