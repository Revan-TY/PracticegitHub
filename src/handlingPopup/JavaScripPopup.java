package handlingPopup;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScripPopup {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");
	Thread.sleep(2000);
	driver.findElement
	(By.xpath("//td[.='Levis Shirt']/preceding-sibling::td[1]/input"))
	.click();
	Thread.sleep(1000);
	driver.findElement(By.id("deleteButton")).click();
    Alert popup = driver.switchTo().alert();
    System.out.println(popup.getText()); //get message of the popup
    popup.sendKeys("product is not good");//pass the data
    //popup.accept();  //ok
    popup.dismiss(); //cancel
    


}
}
