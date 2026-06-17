package readexcel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WriteMultipleData {
	public static void main(String[] args) throws InterruptedException, IOException {
		
		FileInputStream fisss = new FileInputStream("./propertyFiles/config.properties");
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\Desktop\\Testdata.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);// workbook
		XSSFSheet sheet = book.getSheet("shoes");// sheet
		String puma = sheet.getRow(0).getCell(0).getStringCellValue();
		Properties p = new Properties();
		p.load(fisss);// loads the property file
		fisss.close();
		String url = p.getProperty("testUrl");
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@role='button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']")).sendKeys(puma);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@aria-label='Search for Products, Brands and More']")).click();
		Thread.sleep(2000);

		List<WebElement> products = driver.findElements(By.xpath("//a[@class='atJtCj']"));

		for (int i = 1; i < products.size(); i++) {
			WebElement product = products.get(i);// 0 1 2
			String txt = product.getText();
			XSSFRow row = sheet.createRow(i);// row 0 ,1 ,2 ,3
			XSSFCell cell = row.createCell(0);// cell 0
			cell.setCellValue(txt);

		}

		FileOutputStream fos = new FileOutputStream("C:\\Users\\Admin\\Desktop\\Testdata.xlsx");
		book.write(fos);
		book.close();
		fos.close();
		System.out.println("data is written");
		driver.quit();
		fis.close();
	}
}
