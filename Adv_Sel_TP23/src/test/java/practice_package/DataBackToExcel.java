package practice_package;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DataBackToExcel {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws Exception, IOException {
		// TODO Auto-generated method stub
		FileInputStream fis=new FileInputStream("./src/test/resources/Data/TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet2");
		Row row = sh.getRow(1);
		Cell cel = row.createCell(5);
		cel.setCellType(CellType.STRING);
		cel.setCellValue("test");
		
		FileOutputStream fos=new FileOutputStream("./src/test/resources/Data/TestData.xlsx");
		wb.write(fos);
		wb.close();
		System.out.println("executed");
		
	}

}
