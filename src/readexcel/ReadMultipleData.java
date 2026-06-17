package readexcel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadMultipleData {
	public static void main(String[] args) throws IOException {

		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\Desktop\\Testdata.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("Sheet1");
		int rowNUm = sheet.getLastRowNum();
        for(int i=0;i<=rowNUm;i++)
        {
        	XSSFRow row = sheet.getRow(i);
        	for(int j=0;j<row.getLastCellNum();j++)
        	{
        	
        	XSSFCell cell = row.getCell(j);
        	String data = cell.getStringCellValue();
        	System.out.print(data+"\t");     	

        	}
            System.out.println("\t");

        }	
		book.close();
		fis.close();
	}
}
