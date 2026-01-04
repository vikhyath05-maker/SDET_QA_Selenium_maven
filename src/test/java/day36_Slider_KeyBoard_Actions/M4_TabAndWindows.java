package day36_Slider_KeyBoard_Actions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class M4_TabAndWindows {

	public static void main(String[] args) {
		String url = "https://www.opencart.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//driver.switchTo().newWindow(WindowType.TAB);   //Open the next URL in 2nd Tab of the same browser
		driver.switchTo().newWindow(WindowType.WINDOW);   //pen the next URL in another browser
		driver.get("https://testautomationpractice.blogspot.com/");

	}

}
