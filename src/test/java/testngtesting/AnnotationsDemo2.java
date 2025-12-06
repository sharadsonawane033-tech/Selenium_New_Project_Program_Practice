package testngtesting;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationsDemo2 {

	@BeforeMethod
	void login() {
		System.out.println("This is login");
	}

	@AfterMethod
	void logout() {
		System.out.println("This is logout...");
	}

	@Test(priority = 1)
	void search() {
		System.out.println("This is search");
	}

	@Test(priority = 2)
	void advacedsearch() {
		System.out.println("This is advanced search...");
	}

}
