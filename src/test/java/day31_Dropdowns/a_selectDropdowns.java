package day31_Dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class a_selectDropdowns {

	public static void main(String[] args) throws InterruptedException {

		String url = "https://testautomationpractice.blogspot.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement dropdown = driver.findElement(By.xpath("//*[@id='country']"));

		Select select = new Select(dropdown);
		// select.selectByIndex(1);
		 select.selectByValue("germany");
		// select.selectByVisibleText("Germany");

		 Thread.sleep(3000);
	//	 select.deselectByVisibleText("Germany");
		 
	 
		 
		 select.selectByValue("uk");
		List<WebElement> options = select.getOptions();
		System.out.println("Total Options : " + options.size());

		for (int i = 0; i < options.size(); i++) {

			System.out.println(options.get(i).getText());

		}

	}

}
