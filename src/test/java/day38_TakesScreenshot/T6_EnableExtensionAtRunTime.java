package day38_TakesScreenshot;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T6_EnableExtensionAtRunTime {

	public static void main(String[] args) {
		String url = "https://testautomationu.applitools.com/java-programming-course/";
		ChromeOptions option = new ChromeOptions();
		File file = new File(
				"C:\\Users\\ADC\\eclipse-workspace\\SDET_QA_Selenium_maven\\CRX_Extractor\\SelectorsHub-XPath-Helper-Chrome-Web-Store.crx");
		option.addExtensions(file);
		WebDriver driver = new ChromeDriver(option);
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println(" Testing is done");

	}

}
 