package javasriptexecutortesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
	    driver.manage().window().maximize();
	    
	    //single file upload
	    
	    driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys("D:\\Advance java files\\rr.docx");
	    
	    
	
	
	
	
	
	
	}

}
