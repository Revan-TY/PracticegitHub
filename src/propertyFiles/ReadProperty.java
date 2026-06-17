package propertyFiles;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadProperty {
public static void main(String[] args) throws IOException {
	
	FileInputStream fis = new FileInputStream("./propertyFiles/config.properties");
	Properties p = new Properties();
	p.load(fis);//loads the property file
	String url = p.getProperty("testUrl"); // read the value
	System.out.println("This is the test url "+url);
	String usn = p.getProperty("testUsn");
	System.out.println("This is the test usn "+usn);
	String psw=p.getProperty("testPsw");
	System.out.println("This is the test psw "+psw);
	fis.close();
	
	
}
}
