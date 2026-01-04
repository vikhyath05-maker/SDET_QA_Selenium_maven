package day31_Dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

//Assignments-1-with/without using select class
//https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/
//count options, print options, select one option

public class e_Assignment1_select {

	public static void main(String[] args) {

		String url = "https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/";

		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement county = driver.findElement(By.xpath("//*[@name='country']"));

		Select selectCounty = new Select(county);

		// printing all the options

		List<WebElement> countyOptions = selectCounty.getOptions();
		selectCounty.selectByIndex(1);
		selectCounty.selectByVisibleText("India");

		// it will dispaly selected option
		System.out.println("The First Selected Option is : " + selectCounty.getFirstSelectedOption().getText());
		System.out.println("Total Counties in County Dropdown : " + (countyOptions.size() - 1));

		System.out.println("Printing all the County options : ");

		for (WebElement wb : countyOptions) {
			System.out.println(wb.getText());

		}

		// Click on the state
		WebElement state = driver.findElement(By.xpath("//*[@name='state']"));

		// selecting the element
		Select selectState = new Select(state);
		selectState.selectByValue("23");

		List<WebElement> opts = driver.findElements(By.xpath("//*[@name='state']//child::*"));

		System.out.println("Total Options : " + opts.size());

		System.out.println("The selected state is : " + selectState.getFirstSelectedOption().getText());

		System.out.println("Printing all the available options : ");

		for (int i = 0; i < opts.size(); i++) {
			System.out.println(opts.get(i).getText());
		}

	}

}
