package handlingMouseActions;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {
	public static void main(String[] args) throws InterruptedException, AWTException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Admin/Desktop/selinium/A5/keyboardactions.html");
		Thread.sleep(2000);
		WebElement FN = driver.findElement(By.id("fn"));
		WebElement MN = driver.findElement(By.id("mn"));
		WebElement LN = driver.findElement(By.id("ln"));

		Actions act = new Actions(driver);
		act.sendKeys(FN, "admin");
		act.sendKeys(MN, "admin12");
		Action firstAction = act.keyDown(FN, Keys.CONTROL).sendKeys("ax").keyUp(FN, Keys.CONTROL).build();
		Action secondAction = act.keyDown(LN, Keys.CONTROL).sendKeys("v").keyUp(LN, Keys.CONTROL).build();
		firstAction.perform(); // keyDown()
		secondAction.perform(); // keyUp()

	}
}
