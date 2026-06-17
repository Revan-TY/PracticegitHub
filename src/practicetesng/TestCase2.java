package practicetesng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase2 {
    //enabled
	
	@Test
	public void tc_1()
	{	
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.jio.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//div[@data-mode='bold']/a[@href='/mobile']")).click();
		driver.findElement(By.xpath("//a[@href='/selfcare/recharge/mobility/?entrysource=Mobilepage%20header']")).click();
        driver.findElement(By.id("submitNumber")).sendKeys("9865434564");
        driver.findElement(By.xpath("//button[@aria-label='Continue']")).click();
	}
	
}
