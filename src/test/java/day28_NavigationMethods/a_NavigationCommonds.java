package day28_NavigationMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class a_NavigationCommonds {

	public static void main(String[] args) throws InterruptedException {

		String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

		WebDriver driver = new EdgeDriver();
		driver.navigate().to(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// driver.findElement(By.xpath("//*[@class='orangehrm-copyright-wrapper']//descendant::a")).click();

		System.out.println(driver.getCurrentUrl());

		driver.navigate().to("https://www.orangehrm.com/");
		System.out.println(driver.getCurrentUrl());
		Thread.sleep(5000);
		driver.navigate().back();
		// back is written 2 times since application is working when clicking on 2 times
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());

	}

}
