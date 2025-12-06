package tests;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAletrsDemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();

		// Noraml alert with ok button

		/*driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();

		Alert myalert = driver.switchTo().alert();
		System.out.println(myalert.getText());
		myalert.accept();*/
		
		// Confirmation Alert - OK and Cancel
		/*driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Thread.sleep(5000);
		
		//driver.switchTo().alert().accept(); // Close alert using ok button
		driver.switchTo().alert().dismiss();// Close alert using cancel button
		*/

         // Prompt alert - input box
	
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		
		Alert myalert=driver.switchTo().alert();
		myalert.sendKeys("WelCome");
		myalert.accept();
		
		
		
		
		
		
		
		

	}

}
