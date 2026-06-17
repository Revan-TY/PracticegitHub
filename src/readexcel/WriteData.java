package readexcel;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteData {
	public static void main(String[] args) throws IOException {

		XSSFWorkbook book = new XSSFWorkbook(); //workbook
		XSSFSheet sheet = book.createSheet("data"); //sheet
		XSSFRow row = sheet.createRow(0);//row
		XSSFCell cell = row.createCell(0);//cell
		cell.setCellValue("test");//data

		FileOutputStream fos = new FileOutputStream("./Excel/output.xlsx");//location
		book.write(fos);
		book.close();
		fos.close();
		System.out.println("data is written");

	}
}
