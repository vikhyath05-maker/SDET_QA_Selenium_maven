package day33_PaginationTable;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class P1_PaginationTable1 {

	public static void main(String[] args) {

		String url = "https://testautomationpractice.blogspot.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		List<WebElement> totalpages = driver.findElements(By.xpath("//*[@id='pagination']//li"));

		//// *[@id='productTable']//tbody//tr
		List<WebElement> rows = driver.findElements(By.xpath("//*[@id='productTable']//tbody//tr"));

		for (int i = 1; i <= totalpages.size(); i++) {

			if (i > 1) {

				driver.findElement(By.xpath("//*[@id='pagination']//li[" + i + "]//a")).click();
			}

			for (int j = 1; j <= rows.size(); j++) {

				String id = driver.findElement(By.xpath("//*[@id='productTable']//tbody//tr[" + j + "]//td[1]"))
						.getText();
				String name = driver
						.findElement(By.xpath("//*[@id='productTable']//tbody//tr[" + j + "]//td[2]")).getText();
				String price = driver
						.findElement(By.xpath("//*[@id='productTable']//tbody//tr[" + j + "]//td[3]")).getText();
				driver.findElement(By.xpath("//*[@id='productTable']//tbody//tr[" + j + "]//td[4]//input")).click();
				System.out.println(id + "     " + name + "     " + price);
			}
			System.out.println();

		}

	}
}
