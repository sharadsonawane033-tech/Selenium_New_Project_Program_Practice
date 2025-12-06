package testnggrouping;

import org.testng.annotations.Test;

public class PaymentTests
{

	@Test(priority = 1, groups = { "sanity", "Regression", "functional"})
	void paymentinRupees()
	{

		System.out.println("payment in rupees...");

	}

	@Test(priority = 2, groups = { "sanity", "Regression", "functional"})
	void paymentinDollars()
	{

		System.out.println("payment in dollars");

	}

}
