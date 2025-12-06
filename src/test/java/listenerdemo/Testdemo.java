package listenerdemo;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ListenerTest.class)
public class Testdemo {

	@Test
	public void first() {
		System.out.println();
		Assert.assertEquals(true, true);
	}

	@Test
	public void second() {
		System.out.println("Fail...");
		Assert.assertEquals(true, false);
	}

	@Test
	public void third() {
		throw new SkipException("skip");
	}

}
