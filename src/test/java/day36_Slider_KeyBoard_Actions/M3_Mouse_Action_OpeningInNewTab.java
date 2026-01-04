package day36_Slider_KeyBoard_Actions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class M3_Mouse_Action_OpeningInNewTab {

	public static void main(String[] args) {
		String url = "https://www.opencart.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement features = driver.findElement(By.xpath("(//*[text()='Features'])[1]"));

		Actions act = new Actions(driver);

		// click(features)--->Method of actions class
		act.keyDown(Keys.CONTROL).click(features).keyUp(Keys.CONTROL).build().perform();

		String mainWindow = driver.getWindowHandle();

		Set<String> windows = driver.getWindowHandles();

		// List<String> currentWindow = new ArrayList(windows);

		for (String ww : windows) {

			if (driver.switchTo().window(ww).getTitle().equals("OpenCart - Features")) {

				String secondPageText = driver
						.findElement(By.xpath(
								"//h1[contains(text(),'Add products and you’re ready to start accepting orders.')]"))
						.getText();

				System.out.println("2 nd page Text Evaluations : " + secondPageText);
			}

			else {
				driver.switchTo().window(ww);
				String homeText = driver.findElement(By.xpath("//*[text()='Simple to start. Easy to run.']")).getText();
				System.out.println("first page Text Evaluations : " + homeText);

			}

		}
		driver.switchTo().window(mainWindow);
		System.out.println("After The Loop : " + driver.getTitle());
	}

}
