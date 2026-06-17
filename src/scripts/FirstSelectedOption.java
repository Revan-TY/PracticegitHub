package scripts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FirstSelectedOption {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/Admin/Desktop/selinium/dropdown.html");
		Thread.sleep(2000);
		WebElement dropdown = driver.findElement(By.id("country"));
		Select s = new Select(dropdown);
		List<WebElement> options = s.getOptions();
		ArrayList<String> al = new ArrayList<String>();

		for (WebElement option : options) {
			String txt = option.getText();
			al.add(txt);
			System.out.println(txt);
		}
		//TO sort the collection in reverse order 
		Collections.sort(al,Collections.reverseOrder());
		
		System.out.println("============================");
		for (String a : al) {
			System.out.println(a);
		}

		driver.quit();

	}
}
