package waitstesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SelectDropdown {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
	    WebElement drpCountryEle= driver.findElement(By.xpath("//select[@id='country']"));
	    Select drpCountry=new Select(drpCountryEle);
	    
	    //Select option from dropdown
	    
	    //drpCountry.selectByVisibleText("France");
	    //drpCountry.selectByValue("japan");
	    drpCountry.selectByIndex(2);
	    
	}

}
