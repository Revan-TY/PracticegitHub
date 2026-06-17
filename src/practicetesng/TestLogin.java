package practicetesng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestLogin {

	WebDriver driver;

	@BeforeMethod        //102 -Qsp/9214
	public void launchBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}

	@Test(priority = 0)
	public void login() {
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();
		
		System.out.println("This is Login TestCase");
	}

	@Test(priority = 1)
	public void fetchTitle() {
		System.out.println("This is the Title of the Page " + driver.getTitle());
	}

	@Test(priority = 2)
	public void fetchUrl() {
		System.out.println("This is url of the page " + driver.getCurrentUrl());
	}

	@AfterMethod
	public void closeBrowser() {

		driver.quit();

	}

}
