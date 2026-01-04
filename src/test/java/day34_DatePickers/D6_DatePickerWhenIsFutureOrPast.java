package day34_DatePickers;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D6_DatePickerWhenIsFutureOrPast {

	public static void main(String[] args) {
		String url = "https://jqueryui.com/datepicker/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


	}

}
