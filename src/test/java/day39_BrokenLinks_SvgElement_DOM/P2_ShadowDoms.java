package day39_BrokenLinks_SvgElement_DOM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P2_ShadowDoms {

	public static void main(String[] args) throws InterruptedException {

		String url = "https://dev.automationtesting.in/shadow-dom";
		WebDriver driver = new EdgeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// Element is inside single shadow doms
		SearchContext shodow0 = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
		Thread.sleep(1000);
		WebElement ss = shodow0.findElement(By.cssSelector("#shadow-element"));
		System.out.println("Text on single DOM : " + ss.getText());

		// Element is inside 2 shadow doms
		try {
			SearchContext shodow00 = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
			Thread.sleep(1000);
			SearchContext shodow01 = shodow00.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
			WebElement text = shodow01.findElement(By.cssSelector("#nested-shadow-element"));
			System.out.println("Text on nested  DOM : " + text.getText());

			SearchContext shodow000 = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
			Thread.sleep(1000);
			SearchContext shodow011 = shodow000.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
			SearchContext shodow012 = shodow011.findElement(By.cssSelector("#nested-shadow-dom")).getShadowRoot();
			
			WebElement text1 = shodow012.findElement(By.cssSelector("#multi-nested-shadow-element"));

			System.out.println("Text on Multi nested DOM : " + text1.getText());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
