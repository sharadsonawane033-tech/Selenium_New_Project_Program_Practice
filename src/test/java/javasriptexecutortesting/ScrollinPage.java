package javasriptexecutortesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollinPage {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		// ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
	
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//1). scroll down page by pixel number
		
		//js.executeScript("window.scrollBy(0,3000)", "");
	//	System.out.println(js.executeScript("return window.pageYoffset;"));
	
	   // 2. Scroll the page till element is visible
	
	/*	WebElement ele=driver.findElement(By.xpath("//a[normalize-space()='merrymoonmary']"));
		
		js.executeScript("arguments[0].scrollIntoView();", ele);
		System.out.println(js.executeScript("return window.pageYoffset;"));
	*/
	
	//3. scroll page till end of the page
		
		/*js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYoffset;"));
	
	*/
		//go back to initial position
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");

		
	
	}

}
