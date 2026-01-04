package day31_Dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class b_Bootstrap_MultiSelect_Dropdowns {

	public static void main(String[] args) {

		String url = "https://www.jquery-az.com/boots/demo.php?ex=63.0_2";

		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Clicking on the dropdown
		WebElement dropdown = driver.findElement(By.xpath("//*[@class='multiselect-selected-text']"));

		dropdown.click();

		// All the options in an dropdown

		List<WebElement> lable = driver.findElements(By.xpath("//*[@class='checkbox']"));

		System.out.println("Total Options in a dropdown : " + lable.size());

		// printing all the options
		/*
		 * for (WebElement options : list) { System.out.println(options); }
		 */

		for (int i = 0; i < lable.size(); i++) {
			System.out.println(lable.get(i).getText());
		}
		// clicking particular option

		WebElement optionToCheck = driver.findElement(By.xpath("(//*[@type='checkbox'])[6]"));
		optionToCheck.click();

		// click on all the checkboxes using the checkbox Xpath
		List<WebElement> options = driver.findElements(By.xpath("//*[@type='checkbox']"));

	/*	for (WebElement opt : options) {
			opt.click();
		}
*/
		// click on all the checkboxes using the label Xpath
		for (int j = 0; j < lable.size(); j++) {
			String text = lable.get(j).getText();

			if (text.equals(" Java") || text.equals(" Python") || text.equals(" MySQL")) {
				lable.get(j).click();
			}
		}
	}

}
