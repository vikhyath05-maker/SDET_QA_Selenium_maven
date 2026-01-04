package day34_DatePickers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D5_Redbus_calender {

	public static void main(String[] args) throws InterruptedException {

		String url = "https://www.redbus.in/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	     WebElement to =driver.findElement(By.xpath("//*[@id='dest']"));
	     //   to.click();
			
			to.sendKeys("Bangalore");
			
			List<WebElement> tooptions=driver.findElements(By.xpath("//*[@class='sc-dnqmqq dZhbJF']//li//text"));
			
			for(WebElement city : tooptions ) {
				
				if(city.getText().equals("Bangalore")) {
					city.click();
				}
			}
		
		WebElement from =driver.findElement(By.xpath("//*[@id='src']"));
		from.click();
		
		from.sendKeys("Mudhol");
		
		List<WebElement> frmoptions=driver.findElements(By.xpath("//*[@class='sc-dnqmqq dZhbJF']//li//text"));
		
		for(WebElement city : frmoptions ) {
			
			if(city.getText().equals("Mudhol")) {
				city.click();
			}
		}
	//Thread.sleep(2000);
    
		
		
		
	}

}
