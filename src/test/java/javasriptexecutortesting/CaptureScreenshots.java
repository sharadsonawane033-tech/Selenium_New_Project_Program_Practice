package javasriptexecutortesting;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenshots {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		// capture full page screenshot
		/*
		 * TakesScreenshot ts = (TakesScreenshot) driver;
		 * 
		 * File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		 * 
		 * File targetfile=new
		 * File(System.getProperty("user.dir")+"\\screenshot\\fullpage.png");
		 * sourcefile.renameTo(targetfile); //copy source file to target file
		 */

		//2. Capture the screenshot from specific section

		WebElement featuredProducts = driver.findElement(By.xpath("//div[@class='fauxborder-left header-fauxborder-left']"));

		File sourcefile = featuredProducts.getScreenshotAs(OutputType.FILE);

		File targetfile = new File(System.getProperty("user.dir") + "\\screenshot\\featuredProducts.png");
		sourcefile.renameTo(targetfile); // copy source file to target file

	
	
	
	
	
	
	}

}
