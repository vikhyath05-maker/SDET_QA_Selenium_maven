package day31_Dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class c_bootstrap2 {

	public static void main(String[] args) throws InterruptedException {
		String url = "https://www.jquery-az.com/boots/demo.php?ex=63.0_2";

		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// clicking on dropdown
		WebElement bootstrapDopdown = driver.findElement(By.xpath("//button[contains(@class,'multiselect dropdown')]"));
		bootstrapDopdown.click();

		// selecting the particaular option
		driver.findElement(By.xpath("//*[@type='checkbox'][contains(@value,'csharp')]")).click();

		// unchecking the particular option
		driver.findElement(By.xpath("//*[@type='checkbox'][contains(@value,'HTML')]")).click();

		// Printing Total Number of options present in dropdown

		List<WebElement> options = driver.findElements(By.xpath("//*[@class='checkbox']"));

		System.out.println("Total Number of options : " + options.size());

		System.out.println("-------------------------------------------");
		System.out.println("Printing using For each loop");
		for (WebElement opt : options) {
			System.out.println(opt.getText());
		}
		System.out.println("-------------------------------------------");
		System.out.println("Printing using Forloop");
		for (int i = 0; i < options.size(); i++) {
			System.out.println(options.get(i).getText());
		}

		System.out.println("Checking all the options using For each Loop");

		List<WebElement> checkboxes = driver.findElements(By.xpath("//*[@type='checkbox']"));
		System.out.println("total Number of checkboxes : " + checkboxes.size());

/*		System.out.println("checking check boxes using For each loop : ");
		for (WebElement ch : checkboxes) {
			ch.click();
		}
*/
/*		System.out.println("checking check boxes using For loop : ");
		for (int j = 0; j < checkboxes.size(); j++) {
			checkboxes.get(j).click();
		}
*/
		System.out.println("Select Multiple options : ");
		
		Thread.sleep(4000);
		for(WebElement check: options) {
			
			String text =check.getText();
			if(text.equals("Java")||text.equals("Python")) {
				check.click();
			}
		}
		driver.quit();
	}

}
