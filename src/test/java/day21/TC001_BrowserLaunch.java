package day21;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;

public class TC001_BrowserLaunch {
	String url = "https://testautomationu.applitools.com/";

	WebDriver driver;

	@Test
	public void f() {
		System.out.println("Test Method");
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	}

	@BeforeMethod 
	public void beforeMethod() {
		driver = new EdgeDriver();

	}

	@AfterMethod
	public void afterMethod() {
		driver.quit();
	}

}
