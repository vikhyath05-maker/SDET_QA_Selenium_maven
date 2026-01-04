package day35_MouseActions_MouseHover;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class M1_MouseHover {

	public static void main(String[] args) {
		String url = "https://www.qafox.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement course = driver.findElement(By.xpath("//*[@id='menu-item-1073']"));
		
		WebElement options = driver.findElement(By.xpath("(//*[@class='sub-menu'])[1]//li[3]"));
		
		Actions act = new Actions(driver);
		act.moveToElement(course).moveToElement(options).click().build().perform();

	}

}
