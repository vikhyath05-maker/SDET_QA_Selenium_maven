package day32_AutoSuggestions_WebTables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class A_Autosuggestion_Aetna_Drug {

	public static void main(String[] args) throws InterruptedException {

		// setTimeout(()=>{debugger},5000)
		WebDriver driver = new ChromeDriver();
		driver.get(
				"https://qa-enrollmedicare.aetna.com/s/shop?PlanYear=2024&step=PlanList&ZipCode=10001&CountyFIPS=36061");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement drug = driver.findElement(By.xpath("(//*[contains(text(),'Add your Rx drugs')])[1]"));
//
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].click();", drug);

		Thread.sleep(3000);

		WebElement drugSearch = driver.findElement(By.xpath("//*[@placeholder='Search']"));
		drugSearch.sendKeys("atorvas");
		Thread.sleep(3000);

		List<WebElement> list = driver
				.findElements(By.xpath("(//*[@role='listbox'])[1]//li[@role='presentation']//span//span"));
		System.out.println("Total Options : " + list.size());

		String req = "atorvastatin calcium tab 40mg";
		for (int i = 1; i <= list.size(); i++) {

			String act = list.get(i).getText();

			try {

				if (act.equalsIgnoreCase(req)) {
					list.get(i).click();
					WebElement quantity = driver.findElement(By.xpath("//*[@name='drugQuantityDTC']"));
					quantity.clear();
					quantity.sendKeys("60");

					WebElement frequency = driver.findElement(By.xpath("//*[@name='drugFrequencyDTC']"));
					Select select = new Select(frequency);

					select.selectByIndex(3);

					// button[@title='Add Rx drug']
					WebElement addDrugs = driver.findElement(By.xpath("//button[@title='Add Rx drug']"));
					addDrugs.click();
					break;
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		List<WebElement> alldrugs = driver
				.findElements(By.xpath("//*[contains(@class,'frequent-drug nds-grid')]//button"));

		try {

			for (int j = 1; j <= alldrugs.size(); j++) {

				alldrugs.get(j).click();
				Thread.sleep(3000);

				for (int k = 1; k <= list.size(); k++) {

					System.out.println("Total Available options : " + list.size());

					list.get(k).click();
					Thread.sleep(3000);
					break;

				}
				WebElement quantity = driver.findElement(By.xpath("//*[@name='drugQuantityDTC']"));
				quantity.clear();
				quantity.sendKeys("60");

				WebElement frequency = driver.findElement(By.xpath("//*[@name='drugFrequencyDTC']"));
				Select select = new Select(frequency);

				select.selectByIndex(3);

				// button[@title='Add Rx drug']
				WebElement addDrugs = driver.findElement(By.xpath("//button[@title='Add Rx drug']"));
				addDrugs.click();

			}

		} catch (Exception ee) {
			ee.printStackTrace();
		}

	}

}
