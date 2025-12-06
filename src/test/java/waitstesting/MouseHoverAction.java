package waitstesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAction {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		// WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();

		WebElement desktop = driver.findElement(By.xpath("//a[@class='dropdown-toggle']"));
		////a[contains(text(), 'Desktops')]
		WebElement mac = driver.findElement(By.xpath("//a[@class='nav-link']"));

	   Actions act=new Actions(driver);
	   act.moveToElement(desktop).moveToElement(mac).build().perform();
			   
			   
			   
			   
			   
			   
			   
			   
	
	
	}

}
