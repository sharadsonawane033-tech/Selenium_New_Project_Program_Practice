package testngtesting;

import org.testng.annotations.Test;

public class FirstTestCase {

	@Test(priority = -4)

	void openapp() {
		System.out.println("Opening application...");
	}

	@Test(priority = -3)
	void logout() {
		System.out.println("Logout from application...");
	}

	@Test(priority = 0)
	void login() {
		System.out.println("Login to applictaion....");
	}

}
