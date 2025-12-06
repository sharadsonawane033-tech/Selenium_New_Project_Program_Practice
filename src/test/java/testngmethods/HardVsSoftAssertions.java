package testngmethods;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertions {
	/*@Test
	void test_hardassertions()
	{
		System.out.println("Testlogin....");
		System.out.println("Testlogin....");
		
		Assert.assertEquals(1, 2); //Hard assertion
		
		System.out.println("Testlogin....");
		System.out.println("Testlogin....");
		
	}*/
	@Test
	void test_softassertion()
	{
		System.out.println("Testlogin....");
		System.out.println("Testlogin....");
		
		SoftAssert sa=new SoftAssert();
		
		sa.assertEquals(1, 2); //soft assertion
		
		System.out.println("Testlogin....");
		System.out.println("Testlogin....");
		
		sa.assertAll();
		
	}

}
