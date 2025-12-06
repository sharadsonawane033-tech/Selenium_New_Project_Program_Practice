package xpathlocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemo {

	public static void main(String[] args) {

		WebDriver driver= new ChromeDriver();
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    driver.manage().window().maximize();
	    
	    //xpath with single attribute
	    
	   // driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	    
	    //Xpath withb multiple attribute
	    
	    //driver.findElement(By.xpath("//input[@type='password'][@name='password']")).sendKeys("admin123");
	
	   // Xpath with contains
	    
	    //input[contains(@placeholder,'Sea)]
	
	    //driver.findElement(By.xpath("//input[contains(@placeholder,'Pass')]")).sendKeys("admin123");
  
	    // Xpath with starts-with()
	    
	    driver.findElement(By.xpath("//input[starts-with(@placeholder,'Pass')]")).sendKeys("admin123");

	
	
	}

}
