package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://vinothqaacademy.com/mouse-event/");
		driver.manage().window().maximize();

		WebElement dad = driver.findElement(By.xpath("//div[@id='draggableElement']"));
        WebElement drop=driver.findElement(By.xpath("//div[@id='droppableElement']"));
		Actions act = new Actions(driver);
		
		act.dragAndDrop(dad, drop).perform();

	}

}
