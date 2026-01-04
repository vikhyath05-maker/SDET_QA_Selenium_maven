package day27_Waits;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;

public class b_Implicitwait {
	String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	WebDriver driver;

	@Test
	public void TestMethod() {

		driver.findElement(By.xpath("//*[@name='username']")).sendKeys("Admin");

		driver.findElement(By.xpath("//*[@name='password']")).sendKeys("admin123");

		driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();

	}

	@BeforeMethod
	public void beforeMethod() {
		driver = new EdgeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		//Implicit wait waits for 5 seconds
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	@AfterMethod
	public void afterMethod() {
		driver.quit();
	}

}
