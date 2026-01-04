package day42_TestNg1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NewTest {

	String url = "https://testautomationpractice.blogspot.com/";

	WebDriver driver;

	@Test(priority = 1)
	public void Before() {
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@Test(priority = 2)
	public void TestingMethod() {

		List<WebElement> dates = driver.findElements(By.xpath("//*[@class='form-check-input'][@type='checkbox']"));

		System.out.println("Selecting");
		for (int i = 0; i < dates.size(); i++) {
			dates.get(i).click();
		}

		System.out.println("checking selected or not");
		for (int i = 0; i < dates.size(); i++) {
			System.out.println(dates.get(i).isSelected());
		}

		System.out.println("deselecting");
		for (int i = 0; i < dates.size(); i++) {
			dates.get(i).click();
		}

		System.out.println("checking Unchcekd or not");
		for (int i = 0; i < dates.size(); i++) {
			System.out.println(!dates.get(i).isSelected());
		}

		System.out.println("Selecting last 3 checkboxes");
		// Total-requirred===>>7-3=4 is the starting index

		for (int i = 4; i < dates.size(); i++) {
			dates.get(i).click();
		}

	}

	@Test(priority = 3)
	public void After() {
		driver.quit();
	}

}
