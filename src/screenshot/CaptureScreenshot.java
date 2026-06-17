package screenshot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CaptureScreenshot {
	@Test
	public void tc() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com" + "");
//		WebElement element = driver.findElement(By.xpath("//a[.='Sign In']"));
//		File temp = element.getScreenshotAs(OutputType.FILE);
//		File perm = new File("./screenshot/element.png");
//		FileHandler.copy(temp, perm);
//		driver.quit();
	}

}
//File perm = new File("C:\\Users\\Admin\\Desktop\\New folder\\defect.png");//step3