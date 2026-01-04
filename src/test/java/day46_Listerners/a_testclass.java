package day46_Listerners;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.ITestListener;
import org.testng.annotations.AfterClass;


//Suppose we dont want use the XML for configuring the listener class then we can use this direct annotation
//@Listeners(myListener.class)
public class a_testclass  {

	WebDriver driver;

	@BeforeClass
	public void beforeClass() throws Exception {

	   driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}

	@Test(priority = 1)
	public void test1() {

		boolean status = driver.findElement(By.xpath("//img[@alt='company-branding'])")).isDisplayed();
		Assert.assertEquals(status, true);

	}

	@Test(priority = 2,dependsOnMethods="test3")
	public void test2() {

		Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	}

	@Test(priority = 3)
	public void test3() {

		Assert.assertEquals(driver.getTitle(), "OrangeHRM");

	}

	@AfterClass
	public void afterClass() {
		driver.close();
	}

}
