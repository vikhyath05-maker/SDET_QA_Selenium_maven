package day32_AutoSuggestions_WebTables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class b_bjsAutoSuggestions {

	public static void main(String[] args) throws InterruptedException {
		String url = "https://www.bjs.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement search = driver.findElement(By.xpath("//*[@name='search']"));
		search.sendKeys("TV");
		List<WebElement> list = driver
				.findElements(By.xpath("//*[contains(@class,'list-item border-0 list-group-item')]//child::a"));

		System.out.println("Total Number of Available options : " + list.size());

		for (WebElement opt : list) {

			String text = opt.getText();
			if (text.equals("TV Stands & Media Centers")) {
				opt.click();
				break;
			}
		}

		Thread.sleep(5000);
		String act = "We're sorry, we found 0 matches for TV";

		WebElement exp = driver.findElement(By.xpath("(//*[@class='header-container']//child::span)[1]"));

	//	System.out.println("Actual Text : " + act);

	//	System.out.println("Actual Text : " + exp.getText());

		if (act.equals(exp.getText())) {
			System.out.println("Text is correct");
		} else {
			System.out.println("text is wrong ");
		}
	}

}
