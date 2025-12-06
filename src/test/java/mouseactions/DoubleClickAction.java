package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickAction {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://qa-practice.netlify.app/double-click");
		driver.manage().window().maximize();
		
		WebElement dbl=driver.findElement(By.xpath("//button[@id='double-click-btn']"));
		
		Actions act = new Actions(driver);
		
		act.doubleClick(dbl).build().perform();
		
		
		
		
		
	}

}
