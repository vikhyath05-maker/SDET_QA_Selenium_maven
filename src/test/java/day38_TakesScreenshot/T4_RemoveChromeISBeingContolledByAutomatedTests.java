package day38_TakesScreenshot;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T4_RemoveChromeISBeingContolledByAutomatedTests {

	public static void main(String[] args) {
		String url = "https://testautomationu.applitools.com/java-programming-course/";
		ChromeOptions option = new ChromeOptions();
		option.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		//option.setAcceptInsecureCerts(true);
		 		WebDriver driver = new ChromeDriver(option);
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println(" Testing is done");
	}

}
