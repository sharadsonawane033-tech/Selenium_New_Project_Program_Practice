package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectorsDemo1 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//tag id syntax = tag#id
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("T-Shirts");
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("T-Shirts");

		// tag class   syntax= tag.class
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("T-Shirts");
		//driver.findElement(By.cssSelector(".search-box-text")).sendKeys("T-Shirts");
		
		//tag attribute 
		//driver.findElement(By.cssSelector("input[id='small-searchterms']")).sendKeys("T-Shirts");
		//driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("T-Shirts");
		
		//tag class attribute
		
		//driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("T-Shirts");
		driver.findElement(By.cssSelector(".search-box-text[name='q']")).sendKeys("T-Shirts");
        //driver.findElement(By.cssSelector(".button-1 ")).click();
		
		
		
	}

}
