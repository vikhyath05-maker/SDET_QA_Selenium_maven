package day34_DatePickers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class D1_datePicker1 {

	public static void main(String[] args) throws InterruptedException {
		String url = "https://jqueryui.com/datepicker/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// click on the element
		// step 1: Provide the requirred dates

		String year = "2028";
		String month = "August";
		String date = "15";
		// *[@id="datepicker"]

		driver.switchTo().frame(0);
		// Thread.sleep(3000);;
		WebElement datePickor = driver.findElement(By.xpath("//*[@id='datepicker']"));
		datePickor.click();

//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].click();", dd);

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

	}

	public static void futuredate() {

	}

}
