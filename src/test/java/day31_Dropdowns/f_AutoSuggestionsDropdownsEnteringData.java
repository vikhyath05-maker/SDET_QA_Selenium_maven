package day31_Dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class f_AutoSuggestionsDropdownsEnteringData {

	public static void main(String[] args) {
		String url = "https://enrollmedicare.aetna.com/s/shop?tfn=&ZipCode=10001&CountyFIPS=36061&PlanYear=2024&step=PlanList";

		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// clicking on Rx drug cost
		WebElement addRxDrugs = driver.findElement(By.xpath("//button[@data-id='add-drugs-button']"));
		addRxDrugs.click();

		// Entering the drug name
		WebElement drug = driver.findElement(By.xpath("//*[contains(@id,'inputId-545')]"));
		drug.sendKeys("Atorva");

		List<WebElement> options = driver
				.findElements(By.xpath("//li[@role='presentation']//descendant::span//span[contains(text(),'')]"));

		System.out.println("Total Options : " + options.size());

		// WebElement addRx=driver.findElement(By.xpath("//button[@title='Add Rx
		// drug']"));
		// Printing the available options

		for (WebElement opt : options) {
			 
 		String drugs = opt.getText();
 		System.out.println(drugs);
 		 	if (drugs.equals("atorvastatin calcium tab 80mg")) {
				opt.click();
				WebElement addRx = driver.findElement(By.xpath("//button[@title='Add Rx drug']"));
				addRx.click();

			}
 
		}

	}

}
