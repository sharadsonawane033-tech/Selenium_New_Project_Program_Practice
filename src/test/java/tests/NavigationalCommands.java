package tests;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalCommands {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		// driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		// //accepts URL only in the string format

		// URL myurl=new
		// URL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		// driver.navigate().to(myurl);
		
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.navigate().to("https://testautomationpractice.blogspot.com/");

		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().refresh();
		
		
		
		
		
		
		
		
		
		
	}

}
