package methodsOfWebelement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchAllUrl {

	public static void main(String[] args) throws InterruptedException {

		
		
		
		WebDriver driver = new ChromeDriver();                 // xpath expressions
		driver.get("https://www.amazon.in");                    //*
		Thread.sleep(2000);
		
		
		
		
		
	//explicit type casting from WebDriver to TakesScreenshot	
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		
		
		
		
		
		
		
		
		
		
		
		
//		List<WebElement> elements = driver.findElements(By.xpath("//*"));		
//		System.out.println("This are the role of Elements");
//		for(WebElement  element :elements)
//		{
//			System.out.println(element.getAriaRole());
//		}
//		System.out.println("This are the accessible name of Elements");
//		for(WebElement  element:elements)
//		{
//			System.out.println(element.getAccessibleName());
//		}
//		driver.quit();
		
		
		
		
		
	
}
}
