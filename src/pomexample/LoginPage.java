package pomexample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	private WebDriver driver;   //null
    //declaration   [locater's]
	private By usn = By.id("username");
	private By psw = By.name("password");
	private By sub = By.id("submit");

	//Initialization  
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	//Utilization [Action methods.]
	public void enterUsername(String username) {
		driver.findElement(usn).sendKeys(username);
	}

	public void enterPassword(String password) {
		driver.findElement(psw).sendKeys(password);
	}
	
	public void clickSubmit() {
		driver.findElement(sub).click();
	}

}
