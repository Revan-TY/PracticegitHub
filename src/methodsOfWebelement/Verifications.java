package methodsOfWebelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verifications {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/radio?sublist=0");
		Thread.sleep(2000);
		WebElement rb = driver.findElement(By.xpath("//input[@value='Upi']"));
		if (rb.isDisplayed()) {
			if (rb.isEnabled()) {
				if (rb.isSelected()) {
					System.out.println("Element is selected");
				} else {
					rb.click();
				}

			} else {
				System.out.println("Element is disabled");
			}

		} else {
			System.out.println("Element is not displayed");
		}

	}
}
