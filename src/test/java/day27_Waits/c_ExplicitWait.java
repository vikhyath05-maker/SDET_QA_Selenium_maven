package day27_Waits;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;

public class c_ExplicitWait {
	String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	WebDriver driver;

	WebDriverWait wait;

	@Test
	public void f() {

		WebElement userName = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='username']")));

		userName.sendKeys("Admin");

		// driver.findElement(By.xpath("//*[@name='username']")).sendKeys("Admin");
		WebElement password = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='password']")));

		password.sendKeys("admin123");

		// driver.findElement(By.xpath("//*[@name='password']")).sendKeys("admin123");

		driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
	}

	@BeforeMethod
	public void beforeMethod() {
		driver = new EdgeDriver();
	wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get(url);
		driver.manage().window().maximize();
	}

	@AfterMethod
	public void afterMethod() {
		driver.quit();
	}

}
