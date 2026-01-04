package day38_TakesScreenshot;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T5_InCognitiMode {

	public static void main(String[] args) {
		String url = "https://testautomationu.applitools.com/java-programming-course/";
		ChromeOptions option = new ChromeOptions();
		// incognito
		option.addArguments("--incognito");
		//option.addArguments("--headless=new");

		// No Automated messages
		//option.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });
		WebDriver driver = new ChromeDriver(option);
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println(" Testing is done");

	}

}
