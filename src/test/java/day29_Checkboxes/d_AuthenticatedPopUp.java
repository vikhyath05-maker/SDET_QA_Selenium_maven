package day29_Checkboxes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class d_AuthenticatedPopUp {

	public static void main(String[] args) {
		// String url = "https://the-internet.herokuapp.com/basic_auth";

		// Syntax:
		// String syntax =
		// "https:username:password@the-internet.herokuapp.com/basic_auth";
		// Act url String act =
		// "https://admin:admin@the-internet.herokuapp.com/basic_auth";

		String url2 = "https://admin:admin@the-internet.herokuapp.com/basic_auth";

		WebDriver driver = new ChromeDriver();

		driver.get(url2);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		String text = driver.findElement(By.xpath("//*[@class='example']//p")).getText();
		System.out.println(text);
		driver.quit();
	}

}
