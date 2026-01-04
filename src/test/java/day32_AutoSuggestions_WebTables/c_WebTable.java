package day32_AutoSuggestions_WebTables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class c_WebTable {

	public static void main(String[] args) {
		String url = "https://testautomationpractice.blogspot.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));

		System.out.println("Total Number of rows : " + rows.size());

		driver.findElements(By.xpath("//table[@name='BookTable']//tr[1]//th"));

		List<WebElement> columns = driver.findElements(By.xpath("//table[@name='BookTable']//tr[1]//th"));

		System.out.println("Total Number of rows : " + columns.size());

		WebElement data = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[2]"));

		System.out.println("Printing particular data : " + data.getText());

		System.out.println("Header Part : ");

		for (int i = 1; i <= 1; i++) {

			for (int j = 1; j <= columns.size(); j++) {

				WebElement text = driver
						.findElement(By.xpath("//table[@name='BookTable']//tr[" + i + "]//th[" + j + "]"));

				System.out.print(text.getText() + "      ");
			}
			System.out.println();
		}

		System.out.println("===================================================");

		// startng from 2nd we have ignored header part here
		for (int k = 2; k <= rows.size(); k++) {

			for (int m = 1; m <= columns.size(); m++) {

				WebElement dt = driver
						.findElement(By.xpath("//table[@name='BookTable']//tr[" + k + "]//td[" + m + "]"));
				System.out.print(dt.getText() + "          ");
			}
			System.out.println();
		}

		// Printing Mukesh written books

		System.out.println("Printing Book Names : ");
		for (int l = 2; l <= rows.size(); l++) {

			String name = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + l + "]//td[2]")).getText();
			if (name.equalsIgnoreCase("Amit")) {

				String book = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + l + "]//td[1]"))
						.getText();
				System.out.println(name + " " + book);

			}

		}

		System.out.println("-------------------------------------------------");

		double totalAmount = 0;

		for (int ii = 2; ii <=rows.size(); ii++) {
			String amount = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + ii + "]//td[4]")).getText();

			double amt = Double.parseDouble(amount);
			totalAmount = totalAmount + amt;

		}
		System.out.println("Total Amount "+totalAmount);
	}

}
