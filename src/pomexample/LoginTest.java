package pomexample;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
public static void main(String[] args) {
	
	WebDriver driver= new ChromeDriver();  //102 - Qsp/9395
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	driver.get("https://practicetestautomation.com/practice-test-login/");
	LoginPage lp = new LoginPage(driver);
	lp.enterUsername("student");
	lp.enterPassword("Password123");
	driver.navigate().refresh();
	lp.enterUsername("student");
	lp.enterPassword("Password123");
	lp.clickSubmit();
	
	
	
	
	
	
}
}
