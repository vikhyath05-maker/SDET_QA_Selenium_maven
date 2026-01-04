package day29_Checkboxes;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class b_Normal_Confirmation_Prompting_Alerts {

	public static void main(String[] args) {
		String url = "https://the-internet.herokuapp.com/javascript_alerts";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Normal Alert----------");
		driver.findElement(By.xpath("//*[contains(text(),'Click for JS Alert')]")).click();
		Alert alert = driver.switchTo().alert();
		alert.accept();

		String expected = "You successfully clicked an alert";

		String actual = driver.findElement(By.xpath("//*[text()='You successfully clicked an alert']")).getText();

		if (expected.equals(actual)) {
			System.out.println("alert provided correct message");
		} else {
			System.out.println("Alert has not provided correct message");
		}

		System.out.println("Confirmation Alert----------");

		driver.findElement(By.xpath("//*[contains(text(),'Click for JS Confirm')]")).click();
		Alert alert2 = driver.switchTo().alert();

		String alert2Text = alert2.getText();
		System.out.println("alert 2 Text : " + alert2Text);

		// alert2.accept();
		alert2.dismiss();

		String expected2 = "You clicked: Ok";

		String actual2 = driver.findElement(By.xpath("//*[text()='You clicked: Cancel']")).getText();

		if (expected2.equals(actual2)) {
			System.out.println("alert2 Clicked OK");
		} else {
			System.out.println("Alert2 Clicked Cancel");
		}

		System.out.println("Prompting Alert----------");

		driver.findElement(By.xpath("//*[contains(text(),'Click for JS Prompt')]")).click();
		Alert alert3 = driver.switchTo().alert();

		alert3.sendKeys("Bangalore is a Good city");
		alert3.accept();

		String act3 = driver.findElement(By.xpath(" //*[text()='You entered: Bangalore is a Good city']")).getText();
		String exp3 = "You entered: Bangalore is a Good city";

		if (act3.equals(exp3)) {
			System.out.println("alert3 Clicked OK");
		} else {
			System.out.println("Alert3 Clicked Cancel");
		}

	}

}
