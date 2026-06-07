package practice_package;

import java.io.FileInputStream;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CreateOrg_CmdLine {
@Test
public void cmd_line() throws Exception, IOException
{
	String BROWSER = System.getProperty("browser");
	String URL = System.getProperty("url");
	String USERNAME=System.getProperty("username");
	String PASSWORD=System.getProperty("password");
	
	
	Random random=new Random();
	int randomInt=random.nextInt(1000);
	//System.out.println("randomInt");
	
	FileInputStream fis1 = new  FileInputStream("C:\\Users\\anush\\Desktop\\Data\\TestData.xlsx");
	  Workbook wb = WorkbookFactory.create(fis1); 
	  Sheet sheet = wb.getSheet("org");
	  Row row = sheet.getRow(1); 
	  String orgName =row.getCell(2).toString()+randomInt;
	  
	  wb.close();
	 
	
	WebDriver driver=null;
	if(BROWSER.equals("chrome"))
	{driver=new ChromeDriver();
	}else if(BROWSER.equals("firefox")) {
		driver=new ChromeDriver();
	}else if(BROWSER.equals("edge")){
		driver=new ChromeDriver();}
	else {
		driver=new ChromeDriver();
	}
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get(URL);
	
	  driver.findElement(By.name("user_name")).sendKeys(USERNAME);
	  driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
	  driver.findElement(By.id("submitButton")).click();
}
}
