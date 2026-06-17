package handlingframes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrame {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Admin/Desktop/selinium/Frames/NestesdFrame/MainPage.html");
		Thread.sleep(2000);
		driver.findElement(By.id("fn")).sendKeys("****");// first_name
		driver.switchTo().frame("frame1"); // by using name
		driver.findElement(By.id("mn")).sendKeys("$$$$$");
		WebElement frame2 = driver.findElement(By.xpath("//iframe[@id='f2']"));
		driver.switchTo().frame(frame2); // By using address of the frame
		driver.findElement(By.id("ln")).sendKeys("%%%%");
		driver.switchTo().frame(0); // By using address of the frame

		
		
		
		//Statement to navigate from any frame to Mainpage
		//  driver.switchTo().defaultContent();
		
		//Statement to navigate from current frame to parent frame/previous frame
        //  driver.switchTo().parentFrame();
		 // 
		  
		
		
		
		
		
		
	}
}
