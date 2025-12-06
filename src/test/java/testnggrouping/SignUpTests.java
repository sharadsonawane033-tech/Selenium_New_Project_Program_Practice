package testnggrouping;

import org.testng.annotations.Test;

public class SignUpTests {
	
	@Test(priority=1,groups= {"Regression"})
	void signupbyEmail()
	{
		System.out.println("This is signup by email...");
	}
	@Test(priority=2,groups= {"Regression"})
	void signupbyFacebook()
	{
		System.out.println("This is signup by facebook...");
	}
	@Test(priority=1,groups= {"Regression"})
	void signupbyTwitter()
	{
		System.out.println("This is signup by twitter...");
	}

}
