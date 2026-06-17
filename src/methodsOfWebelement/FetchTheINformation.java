package methodsOfWebelement;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTheINformation {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.youtube.com/");
	WebElement element = driver.findElement(By.name("search_query"));
	//getTagName()
	System.out.println("Tag of the Element is  : "+element.getTagName());
	//getAttribute()
	System.out.println("This is the attribute value : "+element.getAttribute("class"));
	//getCssValue()
	System.out.println("This is the font-family : " +element.getCssValue("font-family"));
	// get the location/position of element x,y coordinates
	Point location = element.getLocation();
	System.out.println("This is the Location of the element : "+location);
	System.out.println("This is the x coordinate : "+location.getX());
	System.out.println("This is the y coordinate : "+location.getY());
	// get size of the element (height and width)
	Dimension size = element.getSize();
	System.out.println("This is the size of the element : "+size);
	System.out.println("This is the width : "+size.getWidth());
	System.out.println("This is the Height : "+size.getHeight());
	
	// role of the element  - selenium 4
	System.out.println("This is the role of the Element : "+element.getAriaRole());
	// getAccessibleName  0 - selenium 4
	System.out.println("This is accessible name : "+element.getAccessibleName());
	
	driver.quit();
	
}
}
