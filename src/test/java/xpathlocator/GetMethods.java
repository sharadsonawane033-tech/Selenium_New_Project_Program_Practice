package xpathlocator;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		//get(url) - open the url 
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		//getTtitle()-returns title of the page
		System.out.println(driver.getTitle());

		//getPageSource() - returns source code of the page
		System.out.println(driver.getPageSource());
		
		//getwindowhandle() - returns ID of the single browser window
		// String windowid=driver.getWindowHandle();
		 //System.out.println("Window ID:"+ windowid);
		
		//getwindowhandles() - returns ID'S of the multiple browser windows
		 driver.findElement(By.linkText("OrangeHRM, Inc")).click(); //this will opens new browser window
		 
		 Set<String> windowids=driver.getWindowHandles();
		 System.out.println(windowids);
		 
		
	
	}

}
