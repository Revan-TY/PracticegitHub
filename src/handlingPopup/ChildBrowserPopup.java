package handlingPopup;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildBrowserPopup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleTabs?sublist=3");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[.='Shop Now']")).click();
		Set<String> allTabs = driver.getWindowHandles();// 4
		Iterator<String> al = allTabs.iterator();
		String parent = al.next();    
		WebDriver parentTab = driver.switchTo().window(parent);
		System.out.println(parentTab.getTitle());
		String child1 = al.next();
		WebDriver tab1 = driver.switchTo().window(child1);
		System.out.println(tab1.getTitle());
		String child2 = al.next();
		WebDriver tab2 = driver.switchTo().window(child2);
		System.out.println(tab2.getTitle());
		String child3 = al.next();
		WebDriver tab3 = driver.switchTo().window(child3);
		System.out.println(tab3.getTitle());
		tab3.quit();
	}

}
