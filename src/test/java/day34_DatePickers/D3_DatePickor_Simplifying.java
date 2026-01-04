package day34_DatePickers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D3_DatePickor_Simplifying {

	public static void main(String[] args) {
		String url = "https://jqueryui.com/datepicker/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.switchTo().frame(0);
		// Thread.sleep(3000);;
		WebElement datePickor = driver.findElement(By.xpath("//*[@id='datepicker']"));
		datePickor.click();
		D3_DatePickor_Simplifying dd = new D3_DatePickor_Simplifying();
		dd.pastdate(driver, "2023", "March", "18");
		datePickor.click();
		dd.futuredate(driver, "2028", "March", "18");

	}

	public void pastdate(WebDriver driver, String year, String month, String date) {

		while (true) {
			String currentMonth = driver.findElement(By.xpath("//*[@class='ui-datepicker-month']")).getText();
			String currentYear = driver.findElement(By.xpath("//*[@class='ui-datepicker-year']")).getText();
			if (currentMonth.equals(month) && currentYear.equals(year)) {

				break;
			}

			// Next button
			driver.findElement(By.xpath("//span[text()='Prev']")).click();
		}

		// Selecting the dates:
		List<WebElement> dt = driver.findElements(By.xpath("//*[@class='ui-datepicker-calendar']//tbody//tr//td//a"));

		for (WebElement day : dt) {

			if (day.getText().equals(date)) {
				day.click();
			}
		}
		System.out.println("Past date Selection is done !");
	}

	public void futuredate(WebDriver driver, String year, String month, String date) {

		while (true) {
			String currentMonth = driver.findElement(By.xpath("//*[@class='ui-datepicker-month']")).getText();
			String currentYear = driver.findElement(By.xpath("//*[@class='ui-datepicker-year']")).getText();
			if (currentMonth.equals(month) && currentYear.equals(year)) {

				break;
			}

			// Next button
			driver.findElement(By.xpath("//span[text()='Next']")).click();
		}

		// Selecting the dates:
		List<WebElement> dt = driver.findElements(By.xpath("//*[@class='ui-datepicker-calendar']//tbody//tr//td//a"));

		for (WebElement day : dt) {

			if (day.getText().equals(date)) {
				day.click();
			}
		}
		System.out.println("Future date Selection is done !");
		driver.quit();
	}

}
