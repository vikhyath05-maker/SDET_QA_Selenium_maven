package day30_Frames;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class a_frames {

	public static void main(String[] args) throws InterruptedException {
		String url = "https://ui.vision/demo/webtest/frames/";
		WebDriver driver = new ChromeDriver();

		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// using webelement
		WebElement f1 = driver.findElement(By.xpath("//*[@src='frame_1.html']"));
		driver.switchTo().frame(f1);

		driver.findElement(By.name("mytext1")).sendKeys("Virat Reddy");

		// switching to main frame
		driver.switchTo().defaultContent();

		// switching to 2nd frame
		WebElement f2 = driver.findElement(By.xpath("//*[@src='frame_2.html']"));
		driver.switchTo().frame(f2);

		driver.findElement(By.xpath("//*[@name='mytext2']")).sendKeys("Nihal Reddy");

		// switching to main frame
		driver.switchTo().defaultContent();

		// switching to 3rd frame
		WebElement f3 = driver.findElement(By.xpath("//*[@src='frame_3.html']"));
		driver.switchTo().frame(f3);

		driver.findElement(By.xpath("//*[@name='mytext3']")).sendKeys("Laxmi Reddy");

		// inner frame is present inside the frame
		// switching from frame 3 to inner frame without going back to main frame
		// Switching frame 3 to inner frame using index concept

		driver.switchTo().frame(0);

		driver.findElement(By.xpath("(//*[@class='AB7Lab Id5V1'])[1]")).click();

		// checkboxes
		List<WebElement> checkboxes = driver.findElements(By.xpath("//*[@class='uHMk6b fsHoPb']"));

		// checking all
		for (int i = 0; i < checkboxes.size(); i++) {

			checkboxes.get(i).click();

		}

		// unchecking only 2 nd
		// WebElement ch2 = driver.findElement(By.xpath("(//*[@class='rq8Mwb'])[2]"));
		// ch2.click();

		// unchecking all--it is not working since Xpath are changed after checking
		/*
		 * for (int i = 0; i < checkboxes.size(); i++) {
		 * 
		 * if (checkboxes.get(i).isSelected()) { checkboxes.get(i).click(); }
		 * 
		 * }
		 */

		List<WebElement> uncheckboxes = driver.findElements(By.xpath("//*[@class='rq8Mwb']"));

		for (int j = 0; j < uncheckboxes.size(); j++) {

			uncheckboxes.get(j).click();

		}

		// Assignment Switching to 5th frame
		driver.switchTo().defaultContent();

		// switching to 5th frame
		WebElement f5 = driver.findElement(By.xpath("//*[@src='frame_5.html']"));
		driver.switchTo().frame(f5);

		driver.findElement(By.xpath("//*[@href='https://a9t9.com']")).click();

		// driver.switchTo().frame(0);

		WebElement image = driver.findElement(By.xpath("(//*[@class='responsive-img'])[1]"));

		if (image.isDisplayed()) {
			System.out.println("Yes Image is Dispalyed");
		} else {
			System.out.println("No Image is Not Dispalyed");
		}
		driver.quit();
	}

}
