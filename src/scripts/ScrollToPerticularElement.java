package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollToPerticularElement {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tickets.paytm.com/flights");
		Thread.sleep(2000);
	    WebElement	element_1=driver.findElement(By.xpath("//label[.='Round Trip']"));
	    element_1.click();
		driver.findElement(By.id("flightSearch")).click();
		Thread.sleep(6000);
	String    txt=driver.findElement(By.xpath("//div[@aria-label='onward-flight-card']")).getText();
	   System.out.println(txt);
	   driver.quit();
	}
}
