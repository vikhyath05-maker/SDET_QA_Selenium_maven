package day36_Slider_KeyBoard_Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class M2_KeyBoardActions {

	public static void main(String[] args) throws InterruptedException {
		String url = "https://www.diffchecker.com/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
		
		driver.findElement(By.xpath("(//*[@class='cm-content cm-lineWrapping'])[1]")).sendKeys("Hello Dear Virat");
		
		Actions act=new Actions(driver);
		//CTRL+A
		act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).build().perform();
		
		//CTRL+C
		act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).build().perform();
		
		//CTRL+TAB
	 
		act.keyDown(Keys.TAB).keyUp(Keys.CONTROL).build().perform();
	//	act.keyDown(Keys.TAB).keyUp(Keys.TAB).build().perform();
		
		//CTRL+V
		act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).build().perform();
	
	}

}
