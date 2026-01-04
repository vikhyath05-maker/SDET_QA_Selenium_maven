package day28_NavigationMethods;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class e_MultiWindowExample {

	public static void main(String[] args) throws InterruptedException {
		String url = "https://testautomationpractice.blogspot.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement search = driver.findElement(By.id("Wikipedia1_wikipedia-search-input"));
		search.sendKeys("Selenium");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@class='wikipedia-search-button']")).click();

		Thread.sleep(3000);
		// *[@id='Wikipedia1_wikipedia-search-results'])//div[3]

		List<WebElement> links = driver.findElements(By.xpath("//*[@id='wikipedia-search-result-link']//a"));
		System.out.println("Total Links " + links.size());

		for (int i = 0; i < links.size(); i++) {
			links.get(i).click();
		}

	/*
	 

		driver.findElement(By.xpath("(//*[@id='Wikipedia1_wikipedia-search-results']//child::a)[2]")).click();

		driver.findElement(By.xpath("(//*[@id='Wikipedia1_wikipedia-search-results']//child::a)[3]")).click();

		driver.findElement(By.xpath("(//*[@id='Wikipedia1_wikipedia-search-results']//child::a)[4]")).click();

		driver.findElement(By.xpath("(//*[@id='Wikipedia1_wikipedia-search-results']//child::a)[5]")).click();
   */
		String mainWindow = driver.getWindowHandle();
		Set<String> windows = driver.getWindowHandles();
		System.out.println("Total Windows : " + windows.size());

		System.out.println("Printing window ID's ");

		for (String window : windows) {
			System.out.println(window);
			System.out.println(driver.switchTo().window(window).getTitle());

		}

		for (String curWind : windows) {

			String title = driver.switchTo().window(curWind).getTitle();

			if (title.equals("Selenium - Wikipedia")) {

				System.out.println("Title : " + driver.getTitle());
				System.out.println("Current URL : " + driver.getCurrentUrl());
				// driver.close();

				driver.manage().window().minimize();
			} else if (title.equals("Selenium in biology - Wikipedia")) {

				System.out.println("Title : " + title);
				System.out.println("Current URL : " + driver.getCurrentUrl());
				driver.close();
			} else if (title.equals("Selenium (software) - Wikipedia")) {

				System.out.println("Title : " + title);
				System.out.println("Current URL : " + driver.getCurrentUrl());
				driver.close();
			} else if (title.equals("Selenium disulfide - Wikipedia")) {

				System.out.println("Title : " + title);
				System.out.println("Current URL : " + driver.getCurrentUrl());
				driver.close();
			}

			else if (title.equals("Selenium dioxide - Wikipedia")) {

				System.out.println("Title : " + title);
				System.out.println("Current URL : " + driver.getCurrentUrl());
				driver.close();
			}

		}

		driver.switchTo().window(mainWindow);
		 
		System.out.println("Switching to the main window");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());

	}

}
