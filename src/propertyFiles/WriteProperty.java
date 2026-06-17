package propertyFiles;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WriteProperty {
public static void main(String[] args) throws IOException {
	
	
	Properties p = new Properties();
	p.setProperty("browser", "edge");//write the value
	p.setProperty("testurl", "https://www.fb.com");
	p.setProperty("testusn", "admin");
	p.setProperty("testpsw", "admin@123");
	FileOutputStream fos = new FileOutputStream("./propertyFiles/output.properties",true);
	p.store(fos,"config details");// to store the data in property file
	System.out.println("data is written");
	
	
	
}
}
