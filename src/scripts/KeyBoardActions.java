package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActions {
public static void main(String[] args) throws InterruptedException {
	
	
	WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/Admin/Desktop/selinium/actions.html");
	driver.manage().window().maximize();
	Thread.sleep(2000);
	WebElement firstname = driver.findElement(By.id("fn"));
	WebElement middlename = driver.findElement(By.id("mn"));
	WebElement lastname = driver.findElement(By.id("ln"));
	firstname.sendKeys("admin");
	middlename.sendKeys("admin12");
	Thread.sleep(1000);
	Actions act = new Actions(driver);
	Action firstAction = act.keyDown(firstname,Keys.CONTROL).sendKeys("ax")
			.keyUp(firstname,Keys.CONTROL).build();
	Action secondAction = act.keyDown(lastname,Keys.CONTROL).sendKeys("v")
			.keyUp(lastname,Keys.CONTROL).build();
	Thread.sleep(2000);
	firstAction.perform();
	secondAction.perform();

}
}
