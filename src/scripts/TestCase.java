package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TestCase {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Admin/Desktop/selinium/dropdown.html");
		Thread.sleep(2000);
		WebElement dropdown = driver.findElement(By.id("country"));
		Select s = new Select(dropdown);
		s.selectByIndex(0);//india
		Thread.sleep(1000);
		s.selectByValue("l");//france
		Thread.sleep(1000);
		s.selectByVisibleText("dubai");
		Thread.sleep(1000);
		s.selectByContainsVisibleText("south");
		// s.deselectAll();
		s.deselectByIndex(0);//india
		Thread.sleep(1000);
		s.deselectByValue("l");//france
		Thread.sleep(1000);
		s.deselectByVisibleText("dubai");
		Thread.sleep(1000);
		s.deSelectByContainsVisibleText("south");

	}
}