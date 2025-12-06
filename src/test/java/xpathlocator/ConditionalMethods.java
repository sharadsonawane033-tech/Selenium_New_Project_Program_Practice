package xpathlocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
		driver.manage().window().maximize();

		// isDisplayed
		// WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo
		// store']"));
		// System.out.println("Display status of logo:"+logo.isDisplayed());

		// boolean status=driver.findElement(By.xpath("//img[@alt='nopCommerce demo
		// store']")).isDisplayed();
		// System.out.println("Display status:"+status);

		// isEnabled
		// boolean
		// status=driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();)
		// System.out.println("Enable a status:"+ status);

		// isSelected
		WebElement male_rd = driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement female_rd = driver.findElement(By.xpath("//input[@id='gender-female']"));

		System.out.println("Before Selection.....");
		System.out.println(male_rd.isSelected());// false
		System.out.println(female_rd.isSelected());// false

		System.out.println("After selection male...");
		male_rd.click(); // select radio button

		System.out.println(male_rd.isSelected()); // true
		System.out.println(female_rd.isSelected());// false
		
		boolean newsletterstatus=driver.findElement(By.xpath("//input[@id='Newsletter']")).isSelected();
		System.out.println("News letter checkbox status:"+newsletterstatus);
		
		//browser methods
		
		//close()- close single window
		
		
	}
}
