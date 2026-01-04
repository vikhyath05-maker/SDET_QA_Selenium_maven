package day45_TestNg_dataProviders;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class p1_dataProvider {

	WebDriver driver;
	String url = "https://tutorialsninja.com/demo/index.php?route=account/login";

	@BeforeClass
	public void beforeClass() {
		driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@Test(priority=-1,dataProvider = "dp1")
	public void setUp1(String email, String pwd) {
		driver.get(url);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[@name='email']")).sendKeys(email);
		driver.findElement(By.xpath("//*[@name='password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//*[@type='submit']")).click();

		String title = driver.findElement(By.xpath("//div[@id='content']//h2[text()='My Account']")).getText();

		if (title.equals("My Account")) {
			System.out.println("Login Successfull with Email : " + email);
			Assert.assertTrue(true);
		} else {
			Assert.fail();
		}

	}
	
	@Test(priority=0, dataProvider = "dp2")
	public void setUp2(String email, String pwd) {
		driver.get(url);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[@name='email']")).sendKeys(email);
		driver.findElement(By.xpath("//*[@name='password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//*[@type='submit']")).click();

		String title = driver.findElement(By.xpath("//div[@id='content']//h2[text()='My Account']")).getText();

		if (title.equals("My Account")) {
			System.out.println("Login Successfull with Email : " + email);
			Assert.assertTrue(true);
		} else {
			Assert.fail();
		}
     driver.close();
	}
	

	@DataProvider(name = "dp2")
	Object[][] loginData2() {

		Object data[][] = { { "abc@gmail.com", "test123" }, { "xyz@gmail.com", "test012" },
				{ "john@gmail.com", "test@123" }, { "hanamant71198@gmail.com", "test@123" },
				{ "pavanol123@gmail.com", "test@123" }, { "johncanedy@gmail.com", "test" }, };

		return data;
	}

	
	//This DataProvider is used to send only 0th and 4th index data to the test method
	@DataProvider(name = "dp1", indices= {0,4})
	Object[][] loginData1() {

		Object data[][] = { { "abc@gmail.com", "test123" }, { "xyz@gmail.com", "test012" },
				{ "john@gmail.com", "test@123" }, { "hanamant71198@gmail.com", "test@123" },
				{ "pavanol123@gmail.com", "test@123" }, { "johncanedy@gmail.com", "test" }, };

		return data;
	}
	
	@AfterClass
	public void afterClass() {
		driver.quit();
	}

}
