package day35_MouseActions_MouseHover;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class M2_MouseHover_RightClick {

	public static void main(String[] args) throws InterruptedException {

		String url = "https://swisnl.github.io/jQuery-contextMenu/demo.html";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement right = driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));

		Actions act = new Actions(driver);
		act.contextClick(right).build().perform();

		// normal click
		driver.findElement(By.xpath("//ul[@class='context-menu-list context-menu-root']//li[3]")).click();

		Thread.sleep(3000);
		// Accepting the alert

		Alert alert = driver.switchTo().alert();
		String alertText=alert.getText();
		System.out.println(alertText);
		alert.accept();
		

	}
}
