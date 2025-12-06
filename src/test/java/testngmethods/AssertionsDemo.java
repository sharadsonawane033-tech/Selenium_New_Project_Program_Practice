package testngmethods;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo {

	@Test
		void testTitle()
		{
			String exp_title="opencart";
			String act_title="opencart";
			
		/*	if(exp_title.equals(act_title))
			{
				System.out.println("tets passed");
		}
			else
			{
				System.out.println("tets is fail");
			}
			*/
			
			Assert.assertEquals(exp_title,act_title);
	}

}
