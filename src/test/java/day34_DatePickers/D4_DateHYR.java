package day34_DatePickers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class D4_DateHYR {

	public static void main(String[] args) {
		String url = "https://www.hyrtutorials.com/p/calendar-practice.html";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement firstDate = driver.findElement(By.xpath("//*[@id='first_date_picker']"));
		firstDate.click();
//
//		String year = "2028";
//		String month = "March";
//		String date = "12";
		D4_DateHYR c1 = new D4_DateHYR();
		c1.firstdate(driver, "2028", "March", "12");

		WebElement secondDate = driver.findElement(By.xpath("//*[@id='second_date_picker']"));
		secondDate.click();
		c1.SeconDate(driver, "2021", "April", "12");

		WebElement thirdDate = driver.findElement(By.xpath("//*[@id='third_date_picker']"));
		thirdDate.click();
		c1.ThirdDate(driver, "2031", "Mar", "12");

		WebElement fourthDate = driver.findElement(By.xpath("//*[@id='fourth_date_picker']"));
		fourthDate.click();
		c1.FourthDate(driver, "2032", "Jan", "29");

		WebElement fifthDate = driver.findElement(By.xpath("//*[@id='fifth_date_picker']"));
		fifthDate.click();
		c1.FifthDate(driver, "10");

	}

	public void firstdate(WebDriver driver, String year, String month, String date) {
		while (true) {

			String currentMonth = driver.findElement(By.xpath("//*[@class='ui-datepicker-month']")).getText();
			String currentYear = driver.findElement(By.xpath("//*[@class='ui-datepicker-year']")).getText();

			if (currentMonth.equals(month) && currentYear.equals(year)) {
				break;
			}

			WebElement next = driver.findElement(By.xpath("//*[@class='ui-icon ui-icon-circle-triangle-e']"));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", next);

		}

		List<WebElement> dates = driver.findElements(By.xpath("//*[@class='ui-datepicker-calendar']//tbody//tr//a"));

		for (WebElement day : dates) {
			if (day.getText().equals(date)) {
				day.click();
			}
		}

		System.out.println("Calender 1 selection is done");
	}

	public void SeconDate(WebDriver driver, String year, String month, String date) {
		while (true) {

			String currentMonth = driver.findElement(By.xpath("//*[@class='ui-datepicker-month']")).getText();
			String currentYear = driver.findElement(By.xpath("//*[@class='ui-datepicker-year']")).getText();

			if (currentMonth.equals(month) && currentYear.equals(year)) {
				break;
			}

			WebElement prev = driver.findElement(By.xpath("//*[@class='ui-icon ui-icon-circle-triangle-w']"));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", prev);

		}

		List<WebElement> dates = driver.findElements(By.xpath("//*[@class='ui-datepicker-calendar']//tbody//tr//a"));

		for (WebElement day : dates) {
			if (day.getText().equals(date)) {
				day.click();
			}
		}

		System.out.println("Calender 2 selection is done");
	}

	public void ThirdDate(WebDriver driver, String year, String month, String date) {

		WebElement monthPickor = driver.findElement(By.xpath("//*[@class='ui-datepicker-month']"));
		Select select1 = new Select(monthPickor);
		select1.selectByVisibleText(month);

		WebElement YearPickor = driver.findElement(By.xpath("//*[@class='ui-datepicker-year']"));
		Select select2 = new Select(YearPickor);
		select2.selectByVisibleText(year);

		List<WebElement> dates = driver.findElements(By.xpath("//*[@class='ui-datepicker-calendar']//tbody//tr//a"));

		for (WebElement day : dates) {
			if (day.getText().equals(date)) {
				day.click();
			}
		}

		System.out.println("Calender 3 selection is done");
	}

	public void FourthDate(WebDriver driver, String year, String month, String date) {

		WebElement monthPickor = driver.findElement(By.xpath("//*[@class='ui-datepicker-month']"));
		Select select1 = new Select(monthPickor);
		select1.selectByVisibleText(month);

		WebElement YearPickor = driver.findElement(By.xpath("//*[@class='ui-datepicker-year']"));
		Select select2 = new Select(YearPickor);
		select2.selectByVisibleText(year);

		List<WebElement> dates = driver.findElements(By.xpath("//*[@class='ui-datepicker-calendar']//tbody//tr//a"));

		for (WebElement day : dates) {
			if (day.getText().equals(date)) {
				day.click();
			}
		}

		System.out.println("Calender 4 selection is done");
	}

	public void FifthDate(WebDriver driver, String date) {

		List<WebElement> dates = driver.findElements(By.xpath("//*[@class='ui-datepicker-calendar']//tbody//tr//a"));

		
		for (WebElement day : dates) {
			if (day.getText().equals(date)) {
				try {
					day.click();
				}
				catch(Exception e) {
				//	WebElement d=day;
				//	JavascriptExecutor js = (JavascriptExecutor) driver;
				//	js.executeScript("arguments[0].click();", d);
				}
				 
			}
		}

		System.out.println("Calender 5 selection is done");
	}

}
