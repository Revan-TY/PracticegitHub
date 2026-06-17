package readexcel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadData {
	public static void main(String[] args) throws IOException {

		FileInputStream fis = new FileInputStream("./Excel/Testdata.xlsx");// location
		XSSFWorkbook book = new XSSFWorkbook(fis); // workbook
		XSSFSheet sheet = book.getSheet("Sheet1"); // sheet
		XSSFRow row_0 = sheet.getRow(0);// row
		XSSFCell cell_0 = row_0.getCell(0);// cell
		XSSFCell cell_1 = row_0.getCell(1);
		String usn_1 = cell_0.getStringCellValue();//usn
		String psw_1 = cell_1.getStringCellValue();	//psw	          
		System.out.println(usn_1 +" "+psw_1);	
		book.close();
		fis.close();

	}
}
