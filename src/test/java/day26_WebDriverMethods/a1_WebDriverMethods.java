package day26_WebDriverMethods;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;

public class a1_WebDriverMethods {
	String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	WebDriver driver;

	@Test
	public void Test() {
	}

	@BeforeMethod
	public void beforeMethod() {
		driver = new EdgeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		String currentUrl = driver.getCurrentUrl();
		System.out.println("Current URL of the page : " + currentUrl);

		String title = driver.getTitle();
		System.out.println("Title of the page: " + title);

//		String pageSource = driver.getPageSource();
//		System.out.println("Page Source : " + pageSource);

		String currentWindow = driver.getWindowHandle();
		System.out.println("Current Window ID : " + currentWindow);
		
	 
		 

		driver.findElement(By.xpath("//*[contains(text(),'OrangeHRM, Inc')]")).click();

		System.out.println("Title of the New Window : " + driver.getTitle());

		//Set collection used since it will not allow duplicates 
		Set<String> windows = driver.getWindowHandles();

		System.out.println("Total Number of Windows : " + windows.size());

		for (String window : windows) {
			System.out.println(window);
		}

	}

	@AfterMethod
	public void afterMethod() {
	//	 driver.quit();
	}

}
