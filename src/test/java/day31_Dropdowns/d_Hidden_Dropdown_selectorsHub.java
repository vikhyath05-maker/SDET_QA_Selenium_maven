package day31_Dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class d_Hidden_Dropdown_selectorsHub {

	public static void main(String[] args) {
		String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Entering the name
		WebElement name = driver.findElement(By.xpath("//*[@name='username']"));
		name.sendKeys("Admin");

		// Entering the password
		WebElement password = driver.findElement(By.xpath("//*[@name='password']"));
		password.sendKeys("admin123");

		// Clicking on Login
		WebElement login = driver.findElement(By.xpath("//*[contains(@class,'oxd-button oxd-button')]"));
		login.click();

		// Clicking on PIM
		WebElement pim = driver.findElement(By.xpath("//*[contains(@class,'oxd-text oxd-text')][text()='PIM']"));
		pim.click();

		// clicking on Hidden Element
		WebElement hiddenDropdown = driver.findElement(By.xpath("(//*[@class='oxd-select-text--after'])[3]"));
		hiddenDropdown.click();

		// Total Options in a hidden dropdown
		// do this operation immediately after clicking on hidden dropdown
		List<WebElement> list = driver.findElements(By.xpath("//*[@role='listbox']//child::*[@role='option']//span"));
		System.out.println("total Options in a hidden dropdown are : " + list.size());

		int i=0;
		for (WebElement opt : list) {
			++i;
			System.out.println( i + ")" + opt.getText());
		}

		// Clicking on testing
		WebElement option = driver.findElement(By.xpath("//*[@class='oxd-select-option']//child::*[text()='Testing']"));
		option.click();

	}
}

//Assignments-1-with/without using select class
//https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/
//count options, print options, select one option

//Assignments -2 Hidden Dropdown
//https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
//Loin orange HRM-PIM--Employee status(Dropdown)
//count options, print options, select one option

//Assignment-3-Mlyiselect dropdowns
//https://testautomationpractice.blogspot.com/
//color--try to select atleast 2 dropdowns 



