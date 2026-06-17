package scripts;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenShot {
	public static void main(String[] args) throws IOException, InterruptedException {

		//1.pageLoadTimeOut()
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(2));
		
		//timeout exception
		
	}
}
