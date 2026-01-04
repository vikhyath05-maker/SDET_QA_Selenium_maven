package day36_Slider_KeyBoard_Actions;
import org.openqa.selenium.Point;
import java.awt.Point.*;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class M1_Sliders {

	public static void main(String[] args) {
		String url = "https://testautomationpractice.blogspot.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement slider=driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default']"));
		
//	 	
		System.out.println("Default Location : "+ slider.getLocation()); //930 1496
		//930 1496
		Actions act=new Actions(driver);
		act.dragAndDropBy(slider, 150, 10).build().perform();
		System.out.println("After Location : "+ slider.getLocation());

	}

}
