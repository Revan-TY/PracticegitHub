package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class abcd {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		WebElement usn = driver.findElement(By.id("username"));
		usn.sendKeys("admin");
		driver.navigate().refresh();
		usn.sendKeys("admin");
	}
	// StaleElementReferenceException
	// stale -old
	// Element - component
	// reference - address
	// Exception - invalid/error ]0lh

}
