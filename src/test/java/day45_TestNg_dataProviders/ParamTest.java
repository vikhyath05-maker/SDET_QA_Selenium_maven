package day45_TestNg_dataProviders;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;

public class ParamTest {

	WebDriver driver;

	@Test
	public void LoginData() {
		System.out.println("Hello");
	}

	@Parameters({ "browser", "url" })
	@BeforeClass
	public void beforeClass(String br, String url) {

		switch (br.toLowerCase()) {

		case "chrome":
			new ChromeDriver();
			break;
		case "edge":
			new EdgeDriver();
			break;
		case "firefox":
			new FirefoxDriver();
			break;
		default:
			System.out.println("invalid browser");

		}

		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@AfterClass
	public void afterClass() {
		driver.close();
	}

}
