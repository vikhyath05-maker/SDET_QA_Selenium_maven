package day44_TestNg3;

import org.testng.annotations.Test;

public class A2_LoginTest {

	@Test(priority = 1, groups = { "sanity" })
	public void LoginByEmail() {
		System.out.println("Login By Email");
	}

	@Test(priority = 2, groups = { "sanity" })
	public void LoginByfacebook() {
		System.out.println("Login By Facebook");
	}

	@Test(priority = 3, groups = { "sanity" })
	public void LoginByTwitter() {
		System.out.println("Login By Twitter");

	}
}
