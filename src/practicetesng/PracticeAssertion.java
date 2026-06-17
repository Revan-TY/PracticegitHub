package practicetesng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class PracticeAssertion {

	@Test
	public void verifyTitle()
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String ExpectedResult = "Facebook 2026";   //CRS/SRS
		String ActualResult=driver.getTitle();  // application under test
		SoftAssert s = new SoftAssert();
		s.assertEquals(ActualResult, ExpectedResult);
		System.out.println("Title is virefied");
		driver.quit();
		s.assertAll();//
		
		
		
		
		
		
		
		
		
		
//	assertEquals();
//	assertNotEquals();
//  assertTrue();
//  assertFalse();
//	assertNull();
//	assertNotNull();
//	fail();
	}
}
