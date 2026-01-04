package day28_NavigationMethods;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class b_WindowsHandling {

	public static void main(String[] args) throws Exception {
		String url = "https://www.leafground.com/dashboard.xhtml";
		WebDriver driver = new EdgeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// String patenTitle = driver.getTitle();

		driver.findElement(By.xpath("//*[@id='menuform:j_idt39']")).click();
		
		driver.findElement(By.xpath("//*[@id='menuform:m_window']//descendant::*[3]")).click();

		driver.findElement(By.xpath("(//*[@class='grid button-demo']//descendant::button)[1]")).click();

		Set<String> windows = driver.getWindowHandles();

		// Approach 1: Convert to List, when we have less windows 1/2

		List<String> list = new ArrayList<String>(windows);

		String parent = list.get(0);
		String child = list.get(1);

		driver.switchTo().window(parent);
		System.out.println("Parent Title : " + driver.getTitle());

		driver.switchTo().window(child);
		System.out.println("Parent Title : " + driver.getTitle());

		// driver.quit();

	}
}
