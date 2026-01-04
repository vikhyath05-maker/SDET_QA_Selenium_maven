package day28_NavigationMethods;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class c_MultipleWindows {

	public static void main(String[] args) throws InterruptedException {
		String url = "https://www.leafground.com/dashboard.xhtml";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// String patenTitle = driver.getTitle();

		String mainwind = driver.getWindowHandle();
		driver.findElement(By.xpath("//*[@id='menuform:j_idt39']")).click();

		driver.findElement(By.xpath("//*[@id='menuform:m_window']//descendant::*[3]")).click();

		driver.findElement(By.xpath("//*[@id='j_idt88:j_idt91'][@role='button']")).click();

		Set<String> windows = driver.getWindowHandles();
		System.out.println("total Number of widows ope ned " + windows.size());

		// System.out.println("Printing the Total window names ");

		for (String wid : windows) {
			String tt = driver.switchTo().window(wid).getTitle();
			System.out.println(tt);
		}

		for (String currentWindow : windows) {

			String title = driver.switchTo().window(currentWindow).getTitle();

			if (title.equals("Web Table")) {

				System.out.println("Title : " + title);
				System.out.println("URL " + driver.getCurrentUrl());
				driver.close();

			} else if (title.equals("Dashboard")) {
				System.out.println("Title : " + title);
				System.out.println("URL " + driver.getCurrentUrl());
				driver.manage().window().maximize();

			}

		}
		driver.switchTo().window(mainwind);
		driver.navigate().back();
		driver.navigate().back();
		String hometitle = driver.getTitle();
		System.out.println("Home Title : " + hometitle);
		System.out.println("Home URL : " + driver.getCurrentUrl());
	}
}
