package scripts;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAction {
public static void main(String[] args) throws InterruptedException {
	
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/search?q=mobiles&as=on&as-show=on&otracker=AS_Query_TrendingAutoSuggest_1_0_na_na_na&otracker1=AS_Query_TrendingAutoSuggest_1_0_na_na_na&as-pos=1&as-type=HISTORY&suggestionId=mobiles&requestId=4e2da6c3-9c71-4be4-822f-3c0d03c25d99");
	Thread.sleep(1000);
	driver.findElement(By.xpath("//div[@class='buvtMR' and text()='Apple']/preceding-sibling::div")).click();
	Actions act = new Actions(driver);
	Thread.sleep(2000);
	act.scrollByAmount(0, 300).perform();
	Thread.sleep(2000);
	WebElement node = driver.findElement(By.xpath("(//div[@class='G12X4V'])[1]"));
	act.clickAndHold(node).moveByOffset(100, 0).release().perform();
	WebElement node2 = driver.findElement(By.xpath("(//div[@class='G12X4V'])[2]"));
	Thread.sleep(2000);
	act.clickAndHold(node2).moveByOffset(-50, 0).release().perform();
	Thread.sleep(2000);
	String txt = driver.findElement(By.xpath("//div[@class='RG5Slk']")).getText();
	System.out.println(txt);
	driver.quit();
}
}
