package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider {
public static void main(String[] args) throws InterruptedException {
	
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.globalsqa.com/demoSite/practice/slider/range.html");
	driver.manage().window().maximize();
	Thread.sleep(2000);
	WebElement slider_node = driver.findElement(By.xpath("//div[@id='slider-range']/span[1]"));
	Actions act = new Actions(driver);
	act.clickAndHold(slider_node)
	.moveByOffset(-40, 0)
	.release()
	.perform();
	
	
	
	
	
	
}
}
