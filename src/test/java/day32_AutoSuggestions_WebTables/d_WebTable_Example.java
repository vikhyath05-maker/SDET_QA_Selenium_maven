package day32_AutoSuggestions_WebTables;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import org.openqa.selenium.support.ui.Select;

public class d_WebTable_Example {

 
	public static void main(String[] args) {

		String url = "https://blazedemo.com/";

		WebDriver driver = new EdgeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement from = driver.findElement(By.xpath("//*[@name='fromPort']"));

		Select select1 = new Select(from);

		select1.selectByIndex(4);

		WebElement to = driver.findElement(By.xpath("//*[@name='toPort']"));

		Select select2 = new Select(to);

		select2.selectByIndex(4);

		WebElement btn = driver.findElement(By.xpath("//*[@class='btn btn-primary']"));
		btn.click();

		String text = driver.findElement(By.xpath("(//div[@class='container'])[2]//child::h3")).getText();
		System.out.println("Text on the Flight page : " + text);

		// driver.quit();

		System.out.println("Printing The Table ");

		// Header
		List<WebElement> hd = driver.findElements(By.xpath("//table[@class='table']//thead//tr"));
		List<WebElement> col = driver.findElements(By.xpath("//table[@class='table']//thead//th"));

		for (int i = 1; i <= hd.size(); i++) {

			for (int j = 1; j <= col.size(); j++) {

				WebElement ele1 = driver
						.findElement(By.xpath("(//table[@class='table']//tr)[" + i + "]//th[" + j + "]"));

				System.out.print(ele1.getText() + "  ");
			}
			System.out.println();
		}

		List<WebElement> hdr = driver.findElements(By.xpath("//table[@class='table']//tbody//tr"));

		List<WebElement> data = driver.findElements(By.xpath("//table[@class='table']//thead//th"));

		for (int k = 1; k <= hdr.size(); k++) {

			for (int m = 1; m <= data.size(); m++) {
				WebElement ele = driver
						.findElement(By.xpath("//table[@class='table']//tbody//tr[" + k + "]//td[" + m + "]"));
				System.out.print(ele.getText() + " ");
			}
			System.out.println();
		}

		List<String> s = new ArrayList<String>();

		for (int kk = 1; kk <= hdr.size(); kk++) {

			WebElement ele2 = driver.findElement(By.xpath("//table[@class='table']//tbody//tr[" + kk + "]//td[6]"));

			s.add(ele2.getText());

			System.out.println();
		}
		for (String a : s) {
			System.out.println(a);
		}

		Double[] in = new Double[s.size()];

		for (int d = 0; d < s.size(); d++) {

			in[d] = Double.parseDouble(s.get(d));

		}

	 for(int n=0; n<in.length; n++) {
		 
		 System.out.println(in[n]);
	 }
		
	}

}

////table[@class='table']//tbody//tr[1]//td