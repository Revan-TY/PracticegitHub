package relativeLocater;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
 //StaleElementReference Exception
public class TestCase {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://webdriveruniversity.com/Contact-Us/contactus.html");
		Thread.sleep(2000);
		WebElement form = driver.findElement(By.id("contact_form"));
		WebElement first_name = form.findElement(By.name("first_name"));
		WebElement last_name = form.findElement(By.name("last_name"));
		WebElement email=form.findElement(By.name("email"));
		WebElement submitBtn = form.findElement(By.xpath("//input[@value='SUBMIT']"));
		first_name.sendKeys("admin");
		last_name.sendKeys("admin12");
		email.sendKeys("admin@gmail.com");
		last_name.clear(); //clear the data
		submitBtn.submit();  // submit the form
		//submitBtn.click();  

		
		
		
	    
		
		
	}
		

	
}
