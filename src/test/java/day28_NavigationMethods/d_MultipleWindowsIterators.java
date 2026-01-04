package day28_NavigationMethods;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class d_MultipleWindowsIterators {

	public static void main(String[] args) {
		String url = "https://www.leafground.com/dashboard.xhtml";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// String patenTitle = driver.getTitle();

		driver.findElement(By.xpath("//*[@id='menuform:j_idt39']")).click();

		driver.findElement(By.xpath("//*[@id='menuform:m_window']//descendant::*[3]")).click();

		driver.findElement(By.xpath("//*[@id='j_idt88:j_idt91'][@role='button']")).click();

		Set<String> windows = driver.getWindowHandles();
		System.out.println("total Number of windows opened " + windows.size());

		Iterator<String> it = windows.iterator();

		String parent = it.next();
		String child1 = it.next();
		String child2 = it.next();

		String parent1 = driver.switchTo().window(parent).getTitle();
		System.out.println("Parent 1 Title " + parent1);
	//	driver.close();

		String child1Title = driver.switchTo().window(child1).getTitle();
		System.out.println("child 1 Title " + child1Title);
		driver.close();

		String child2Title = driver.switchTo().window(child2).getTitle();
		System.out.println("child 2 Title " + child2Title);
		driver.close();
	}

}
