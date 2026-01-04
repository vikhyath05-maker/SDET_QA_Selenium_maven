package day32_AutoSuggestions_WebTables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class a_AutoSuggestions {

	public static void main(String[] args) throws InterruptedException {

		String url = "https://www.google.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement search = driver.findElement(By.xpath("//*[@name='q' and @role='combobox']"));

		search.sendKeys("icc");
		Thread.sleep(5000);

		List<WebElement> list = driver.findElements(By.xpath("//*[contains(@class,'G43f7e')]//child::li"));
		System.out.println("total options : " + list.size());
		
		System.out.println("Printing all the avialble options : ");
		for(WebElement op : list) {
			System.out.println(op.getText());
		}

		for (int i = 0; i < list.size(); i++) {

			String text = list.get(i).getText();

			if (text.contains("world cup 2024")) {
				list.get(i).click();
				break;
			}

		}
		driver.quit();
	}

}
