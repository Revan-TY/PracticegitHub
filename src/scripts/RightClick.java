package scripts;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {
	public static void main(String[] args) throws InterruptedException, AWTException {
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.selenium.dev/");
	driver.manage().window().maximize();
	Thread.sleep(2000);
WebElement Downloads = driver.findElement(By.xpath("//span[.='Downloads']"));
	Actions act = new Actions(driver);
	act.contextClick(Downloads).perform();
	Thread.sleep(1000);
	//keyboard actions on OS level 
	Robot r= new Robot();
	r.keyPress(KeyEvent.VK_DOWN);
	r.keyRelease(KeyEvent.VK_DOWN);
	Thread.sleep(1000);
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);
	
	
	
	
	
	
}
}
