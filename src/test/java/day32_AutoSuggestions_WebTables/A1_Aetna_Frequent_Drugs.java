package day32_AutoSuggestions_WebTables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A1_Aetna_Frequent_Drugs {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get(
				"https://qa-enrollmedicare.aetna.com/s/shop?PlanYear=2024&step=PlanList&ZipCode=10001&CountyFIPS=36061");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement drugbtn = driver.findElement(By.xpath("(//*[contains(text(),'Add your Rx drugs')])[1]"));
//
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].click();", drugbtn);

		List<WebElement> druglist = driver
				.findElements(By.xpath("//div[contains(@class,'frequent-drug nds-grid')]//button//p"));

		// List<WebElement> drugs =
		// driver.findElements(By.cssSelector("your_selector_for_drug_links"));

		// Iterate over each drug link
		for (WebElement drug : druglist) {

			js.executeScript("arguments[0].click();", drug);
			// drug.click(); // Click on the drug link

			// Wait and click the first suggestion
			wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("((//*[@role='listbox'])[1]//li[@role='presentation']//span//span)[1]")));
			List<WebElement> suggestions = driver
					.findElements(By.xpath("(//*[@role='listbox'])[1]//li[@role='presentation']//span//span"));
			suggestions.get(0).click(); // Click the first suggestion

			// Wait and click the "Add Rx drug" button
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@title='Add Rx drug']")));
			WebElement bb = driver.findElement(By.xpath("//button[@title='Add Rx drug']"));

			js.executeScript("arguments[0].click();", bb);
			// Optional: wait for some confirmation or navigate back if necessary
			Thread.sleep(1000); // Wait for 1 second (adjust as necessary)

		}
		WebElement eee = driver.findElement(By.xpath("//p[@class='drug-info-text']"));

		System.out.println("Drug added details : " + eee.getText());

		driver.findElement(By.xpath("//*[text()='Done']")).click();

	}
}
