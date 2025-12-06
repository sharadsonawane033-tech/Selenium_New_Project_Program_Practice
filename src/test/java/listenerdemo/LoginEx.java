package listenerdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ListenerTest.class)
public class LoginEx {
	
	WebDriver driver;
	
	@Test
   public void loginPass() {
		driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		String actTitle=driver.getTitle();
	}
	@Test
	   public void loginFail() {
			driver=new ChromeDriver();
			driver.get("https://tutorialsninja.com/demo/");
			driver.manage().window().maximize();
			String actTitle=driver.getTitle();
			String expTitle="JavaByKiran | Log in";
			Assert.assertEquals(actTitle,expTitle);
		}
}
