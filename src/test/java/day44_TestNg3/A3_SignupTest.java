package day44_TestNg3;

import org.testng.annotations.Test;

public class A3_SignupTest {

	@Test(priority = 1, groups = { "Regression" })
	public void signUpByEmail() {
		System.out.println("Signup By Email");
	}

	@Test(priority = 2, groups = { "Regression" })
	public void signUpByfacebook() {
		System.out.println("Signup By Facebook");
	}

	@Test(priority = 3, groups = { "Regression" })
	public void signUpByTwitter() {
		System.out.println("Signup By Twitter");

	}
}
