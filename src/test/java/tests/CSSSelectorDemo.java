package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectorDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
	    driver.findElement(By.xpath("//li[@class='selected']//span[@class='tabsCircle appendRight5']")).click();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8000));
	    driver.findElement(By.xpath("//input[@id='fromCity']")).sendKeys("Pune");
	    driver.findElement(By.xpath("//li[@id='react-autowhatever-1-section-0-item-0']")).click();
	
	
	
	}

}
