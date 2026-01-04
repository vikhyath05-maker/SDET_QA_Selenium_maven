package day33_PaginationTable;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class P2_PaginationTableHRM {

	public static void main(String[] args) {
		String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		WebDriver driver = new EdgeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.xpath("//*[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//*[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//*[@type='submit']")).click();

		driver.findElement(By.xpath("//span[text()='PIM']")).click();

		String records = driver
				.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span")).getText();
		System.out.println("Total Records : "+records);
		int recordss=driver.findElements(By.xpath(" (//div[contains(@class,'oxd-table-body')]//child::div[@class='oxd-table-card'])")).size();
		
		
		
		for(int i=1; i<=recordss; i++) {
			
		 
		//	javaScriptExecutor js=JavaScriptExecutor (driver);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement ch=driver.findElement(By.xpath("(//div[contains(@class,'oxd-table-body')]//child::div[@class='oxd-table-card'])["+i+"]//input"));
		//	js.executeScript("arguments[0].click();", drugbtn);
			js.executeScript("arguments[0].click();", ch);
			String id=driver.findElement(By.xpath("(//div[contains(@class,'oxd-table-body')]//child::div[@class='oxd-table-card'])["+i+"]//div[2]//div")).getText();
			String fname=driver.findElement(By.xpath("(//div[contains(@class,'oxd-table-body')]//child::div[@class='oxd-table-card'])["+i+"]//div[3]//div")).getText();
			String lname=driver.findElement(By.xpath("(//div[contains(@class,'oxd-table-body')]//child::div[@class='oxd-table-card'])["+i+"]//div[4]//div")).getText();
		
		System.out.print(id +"       "+fname+ "      " +lname);
		System.out.println();
		}
		 

	}

}
