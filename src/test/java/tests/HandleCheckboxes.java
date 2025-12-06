package tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckboxes {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		// Select the specific checkbox
		// driver.findElement(By.xpath("//input[@id='sunday']")).click();

		// select all the checkboxes
		List<WebElement> checkboxes = driver
				.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));

		/*
		 * for(int i=0;i<checkboxes.size();i++)
		 * 
		 * { checkboxes.get(i).click(); }
		 */
		/*
		 * for(WebElement checkbox:checkboxes) { checkbox.click(); }
		 */

		// 3 Select last 3 checkboxes
		// total no of checkboxes-how many checkboxes want to select=starting index
		// 7-3=4
		/*
		 * for(int i=4;i<checkboxes.size();i++) { checkboxes.get(i).click(); }
		 */
		// select first 3 checkboxes

		/*
		 * for(int i=0;i<3;i++) { checkboxes.get(i).click(); }
		 */
		// 5. Unselect checkboxes if they are selected

		// for(WebElement checkbox:checkboxes)
		for (int i = 0; i < 3; i++) {
			checkboxes.get(i).click();
		}
		Thread.sleep(5000);
		for (int i = 0; i < checkboxes.size(); i++) {
			checkboxes.get(i).click();
		}
	}

}
