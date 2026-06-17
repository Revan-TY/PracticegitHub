package synchronization;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class ExampleExplicit {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");

		FluentWait<WebDriver> fw = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10)) // max timeout
				.pollingEvery(Duration.ofSeconds(2)) // controlling the polling period
				.ignoring(NoSuchElementException.class); // ignoring the exception
		// timeout
		// titleCOntains()
		System.out.println(driver.getTitle());
		driver.quit();
		// to locate the element using explicit wait
		WebElement search = fw.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));

	}
}
