package practice_package;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleData {

	public static void main(String[] args) throws Exception, IOException {
		// TODO Auto-generated method stub
FileInputStream fis=new FileInputStream("./src/test/resources/Test/products.xlsx");
Workbook wb = WorkbookFactory.create(fis);
Sheet sh = wb.getSheet("Sheet1");
//To read All the data
int rowcount=sh.getLastRowNum();
for(int i=1;i<=rowcount;i++)
{
	Row row = sh.getRow(i);
String cloumn1Data = row.getCell(0).toString();
String cloumn2Data = row.getCell(1).toString();
System.out.println(cloumn1Data +"\t"+cloumn2Data);
}
wb.close();
	}

}


