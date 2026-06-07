package Assignments;

import java.io.FileInputStream;


import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dataFromFlipkartToExcel {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://www.flipkart.com/");
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
driver.findElement(By.xpath("//input[@name='q']")).sendKeys("puma");
Thread.sleep(2000);
 WebElement Products = driver.findElement(By.xpath("//*[local-name()='svg']"));
Products.click();
Thread.sleep(2000);
 XSSFWorkbook workbook = new XSSFWorkbook();
 XSSFSheet sheet = workbook.createSheet("puma Products");
 int rowNum=0; 
 XSSFRow header = sheet.createRow(rowNum++);
 header.createCell(0).setCellValue("Product Name");
List<WebElement> all_products = driver.findElements(By.xpath("//a[@class='WKTcLC']"));
for(WebElement all:all_products)
{
	String names = all.getText();
	XSSFRow row = sheet.createRow(rowNum++);
	row.createCell(0).setCellValue(names);
	System.out.println(names);
}
  header.createCell(1).setCellValue("Product Price");
   List<WebElement> all_price =driver.findElements(By.xpath("//div[@class='Nx9bqj']")); 
   for (WebElement allP:all_price)
   {
	   String price = allP.getText(); 
	   XSSFRow row1 = sheet.createRow(rowNum++);
	   row1.createCell(1).setCellValue(price);
 System.out.println(price);
 }
  FileOutputStream fos=new FileOutputStream("./src/test/resources/products/flipkartPP4.xlsx");
  workbook.write(fos);
  workbook.close();
 System.out.println("done");
	}

}
/*
 * FileInputStream fis=new
 * FileInputStream("/src/test/resources/Test/products.xlsx"); Workbook wb
 * =WorkbookFactory.create(fis); Sheet sh = wb.getSheet("Sheet2"); Row row =
 * sh.createRow(0); row.createCell(0).setCellValue("Product name");
 * row.createCell(1).setCellValue("Price");
 */