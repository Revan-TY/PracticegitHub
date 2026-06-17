package scripts;

import java.time.Duration;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class waits {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");

		FluentWait<WebDriver> fw = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(10)) // max timeout
				.pollingEvery(Duration.ofSeconds(2))// every 2 seconds
				.ignoring(NoSuchElementException.class);// ignore exception
		//tc1
		fw.until(ExpectedConditions.urlContains("google"));
		System.out.println(driver.getCurrentUrl());	
		//tc2
		fw.until(ExpectedConditions.titleContains("Goo"));
		System.out.println(driver.getTitle());
		driver.quit();

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		WebDriverWait ew = new WebDriverWait(driver, Duration.ofSeconds(10));
//		//urlContains 
//		ew.until(ExpectedConditions.urlContains(".com"));
//		System.out.println(driver.getCurrentUrl());
//		//titleContains()
//		ew.until(ExpectedConditions.titleContains("Google"));
//		System.out.println(driver.getTitle());
//		//visibilityOfElementLocated()
//		WebElement search = ew.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@aria-label='Search']")));
//		   search.sendKeys("selenium ");
//		driver.quit();

	}
}
