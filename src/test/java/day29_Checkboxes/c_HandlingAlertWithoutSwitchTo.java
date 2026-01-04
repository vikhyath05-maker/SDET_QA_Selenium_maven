package day29_Checkboxes;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class c_HandlingAlertWithoutSwitchTo {

	public static void main(String[] args) {
		String url = "https://the-internet.herokuapp.com/javascript_alerts";
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		System.out.println("Normal Alert----------");
		driver.findElement(By.xpath("//*[contains(text(),'Click for JS Alert')]")).click();
		
		//wait.until(ExpectedConditions.alertIsPresent());
		
		Alert alert =wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
		String expected = "You successfully clicked an alert";

		String actual = driver.findElement(By.xpath("//*[text()='You successfully clicked an alert']")).getText();

		if (expected.equals(actual)) {
			System.out.println("alert provided correct message : "+ actual);
		} else {
			System.out.println("Alert has not provided correct message");
		}


	}

}
