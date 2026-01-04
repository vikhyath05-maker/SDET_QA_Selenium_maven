package day43_TestNg2;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;

public class A2_BeforeClassAfterClass {
	@Test
	public void Test2() {

		System.out.println("Hi This is Test 2");
	}

	@Test(priority = -1)
	public void Test1() {
		System.out.println("Hi This is Test 1");
	}

	@BeforeClass
	public void beforeClass() {

		System.out.println("Hi This is Before Class");
	}

	@AfterClass
	public void afterClass() {

		System.out.println("Hi This is After Class");
	}

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Hi This is BeforeSuite Method");
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("HHi This is AfterSuite Method");
	}

}

