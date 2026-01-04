package day32_AutoSuggestions_WebTables;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class d_BlazeDemo {

	public static void main(String[] args) throws InterruptedException {
//Lowest fare clicking
		String url = "https://blazedemo.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement homepageText = driver.findElement(By.xpath("//*[@class='jumbotron']//h1"));

		System.out.println(homepageText.getText());

		// From
		WebElement from = driver.findElement(By.xpath("//select[@name='fromPort']"));
		Select select = new Select(from);
		select.selectByIndex(6);

	//	Thread.sleep(2000);
		WebElement to = driver.findElement(By.xpath("//select[@name='toPort']"));
		Select select2 = new Select(to);
		select2.selectByIndex(1);

		WebElement flight = driver.findElement(By.xpath("//*[@value='Find Flights']"));
		flight.click();

		WebElement flightpage = driver.findElement(By.xpath("//div[@class='container']//h3"));

		System.out.println(flightpage.getText());

		List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table']//tbody//tr"));

		String a[] = new String[rows.size()];

		for (int i = 1; i <= rows.size(); i++) {

			String data = driver.findElement(By.xpath("//table[@class='table']//tbody//tr[" + i + "]//td[6]"))
					.getText();
			a[i - 1] = data;

		}

		System.out.println("============================");
		System.out.println("Printing the String before sorting : ");
		for (String bf : a) {
			System.out.println(bf);
		}
		
		System.out.println("============================");
		System.out.println("Printing the String After sorting : ");

		// sorting the array
		Arrays.sort(a);

		for (String bff : a) {
			System.out.println(bff);
		}
		System.out.println("============================");
		
		String minPrice=a[0];
		
		for (int k = 1; k <= rows.size(); k++) {

			String data2 = driver.findElement(By.xpath("//table[@class='table']//tbody//tr[" + k + "]//td[6]"))
					.getText();

			if (minPrice.equals(data2)) {
				// Thread.sleep(3000);
				driver.findElement(By.xpath("//table[@class='table']//tbody//tr[" + k + "]//td[1]")).click();
				break;
			}
		}

		WebElement finalText = driver.findElement(By.xpath("(//div[@class='container'])[2]//h2"));

		System.out.println(finalText.getText());

		System.out.println("Flight Details: ");

		List<WebElement> details = driver.findElements(By.xpath("(//div[@class='container'])[2]//p"));

		for (int m = 1; m <= details.size(); m++) {

			String dtl = driver.findElement(By.xpath("(//div[@class='container'])[2]//p["+ m +"]")).getText();

			System.out.println(dtl);
		}

		WebElement name=driver.findElement(By.xpath("//input[@name='inputName']"));
		name.sendKeys("Virat Reddy");
		
		WebElement address=driver.findElement(By.xpath("//input[@name='address']"));
		address.sendKeys("Bagalkot, Karnataka, India");
		
		WebElement city=driver.findElement(By.xpath("//input[@name='city']"));
		city.sendKeys("Mudhol");
		
		WebElement state=driver.findElement(By.xpath("//input[@name='state']"));
		state.sendKeys("Karnataka");
		
		WebElement zip=driver.findElement(By.xpath("//input[@name='zipCode']"));
		zip.sendKeys("10001");
		
		WebElement cardType=driver.findElement(By.xpath("//select[@name='cardType']"));
		Select card= new Select(cardType);
		card.selectByIndex(2);
		
		WebElement cardNumber =driver.findElement(By.xpath("//input[@name='creditCardNumber']"));
		cardNumber.sendKeys("1DB16ME0334");
		
		WebElement month=driver.findElement(By.xpath("//input[@name='creditCardMonth']"));
		month.clear();
		month.sendKeys("7");
		
		WebElement year=driver.findElement(By.xpath("//input[@name='creditCardYear']"));
		year.clear();
		year.sendKeys("2023");
		
		WebElement nameonCard=driver.findElement(By.xpath("//input[@name='nameOnCard']"));
	 
		nameonCard.sendKeys("Virat Reddy-*-Nihal Reddy");
		
		WebElement checkbox=driver.findElement(By.xpath("//input[@name='rememberMe']"));
		checkbox.click();
		
		
		WebElement btn=driver.findElement(By.xpath("//input[@value='Purchase Flight']"));
		btn.click();
		
		
		WebElement finalMessage=driver.findElement(By.xpath("//div[@class='container hero-unit']//h1"));
		
		System.out.println(finalMessage.getText());
		
		//System.out.println("Done");
	//	Thread.sleep(3000);
		driver.quit();
	}
}
