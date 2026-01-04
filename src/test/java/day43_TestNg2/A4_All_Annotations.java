package day43_TestNg2;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class A4_All_Annotations {
	@Test
	public void f() {
		System.out.println("Test Method");
	}

	@BeforeMethod
	public void beforeMethod() {

		System.out.println("Before Test Method");
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("After Test Method");
	}

	@BeforeClass
	public void beforeClass() {
		System.out.println("Before class Method");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("After class Method");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("Before Test Method");
	}

	@AfterTest
	public void afterTest() {
		System.out.println("After Test Method");
	}

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Before Suite Method");
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("After Suite Method");
	}

}
