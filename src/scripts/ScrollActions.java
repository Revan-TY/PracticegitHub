package scripts;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollActions {
	public static void main(String[] args) throws InterruptedException {

		//WebDriver driver = new ChromeDriver();
		//driver.get("https://www.netflix.com/in/");
	//	Thread.sleep(2000);
	//	JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");//bottem
//		Thread.sleep(2000);
//		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");//top
//        
        
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/scroll/newTabHorizontal");
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		 js.executeScript("window.scrollBy(document.body.scrollWidth,0)");
		 Thread.sleep(2000);
		 js.executeScript("window.scrollBy(-document.body.scrollWidth,0)");
		
		
		
		
	}
}
