package handlingDisabledAndScrollActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollAction {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://www.flipkart.com/");
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   driver.findElement(By.xpath("//span[@role='button']")).click();
	    driver.findElement(By.name("q")).sendKeys("mobiles");
	    driver.findElement(By.xpath("//button[@title='Search for Products, Brands and More']")).click();
	    driver.findElement(By.xpath("//div[@data-id='MOBHMGHQ7MHMMHJZ']")).click();
	}
}		
		
