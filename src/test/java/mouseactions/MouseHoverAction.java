package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		WebElement account=driver.findElement(By.xpath("//span[normalize-space()='Account & Lists']"));
		WebElement signin=driver.findElement(By.xpath("//span[@class='nav-action-inner']"));
		
		Actions act=new Actions(driver);
		
		//Mouse hover action
		//act.moveToElement(account).moveToElement(signin).click().build().perform();
		act.moveToElement(account).moveToElement(signin).click().perform();

		
		
		
		
		
	
	
	
	}

}
