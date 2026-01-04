package day37_JavascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class J1_JavascriptSendkeys_ClickMethods {

	public static void main(String[] args) {
		String url = "https://testautomationpractice.blogspot.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement name=driver.findElement(By.xpath("//*[@id='name']"));
		
		js.executeScript("arguments[0].setAttribute('value','Virat')", name);
		
		WebElement email=driver.findElement(By.xpath("//*[@id='email']"));
		js.executeScript("arguments[0].setAttribute('value','Nihal123')", email);
		
		
		WebElement male=driver.findElement(By.xpath("//*[@id='male']"));
		js.executeScript("arguments[0].click()", male);
		
		WebElement monday=driver.findElement(By.xpath("//*[@id='monday']"));
		js.executeScript("arguments[0].click()", monday);
	 
	}

}
