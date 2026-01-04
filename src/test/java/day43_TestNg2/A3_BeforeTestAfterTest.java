package day43_TestNg2;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class A3_BeforeTestAfterTest {
	@Test
	public void f() {
		System.out.println("Hi This is Test Method in BeforeTest&After Test Class");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("Hi This is BeforeTest Method");
	}

	@AfterTest
	public void afterTest() {
		System.out.println("HHi This is AfterTest Method");
	}

}
