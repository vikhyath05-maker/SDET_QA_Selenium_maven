package day28_NavigationMethods;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class f_WindowAetna {

	public static void main(String[] args) throws InterruptedException {
		String url = "https://enrollmedicare.aetna.com/s/shop?step=PlanList&PlanYear=2024&ZipCode=10001&CountyFIPS=36061";
		WebDriver driver = new EdgeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.findElement(By.xpath("(//*[@class='nds-button_link no-l-padding'])[1]")).click();

		String main = driver.getWindowHandle();

		Set<String> windows = driver.getWindowHandles();

		for (String ws : windows) {
			System.out.println(driver.switchTo().window(ws).getTitle());
	

		}
	}

}
