package Practice_ContactTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateContactWithSupportDataTest {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		FileInputStream fis = new
				  FileInputStream("C:\\Users\\anush\\Desktop\\commondata.properties");
				  Properties pobj=new Properties();
				  pobj.load(fis);
				 
				 
				
				String BROWSER = pobj.getProperty("browser");
				String URL = pobj.getProperty("url");
				String USERNAME= pobj.getProperty("username");
				String PASSWORD= pobj.getProperty("password");
				
				
				Random random=new Random();
				int randomInt=random.nextInt(1000);
				//System.out.println("randomInt");
				
				FileInputStream fis1 = new  FileInputStream("C:\\Users\\anush\\Desktop\\Data\\TestData.xlsx");
				  Workbook wb = WorkbookFactory.create(fis1); 
				  Sheet sheet = wb.getSheet("Contact");
				  Row row = sheet.getRow(1); 
				  String LastName =row.getCell(2).toString()+randomInt;
			
				  
				  wb.close();
				 
				//polymorphisam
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
				  
				  //navigate to contact module
				  driver.findElement(By.linkText("Contacts")).click();
				  
				  driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
				  
				  //step3:click on create organization button
				  
				  Date dateObj = new Date();
				  System.out.println(dateObj);
				 SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
				 String StartDate = sim.format(dateObj);
			
				 
				 //to get calender
				Calendar cal = sim.getCalendar();
				cal.add(Calendar.DAY_OF_MONTH, 30);
				String EndDate = sim.format(cal.getTime());
				
				driver.findElement(By.name("lastname")).sendKeys(LastName);
				driver.findElement(By.name("support_start_date")).clear();
				driver.findElement(By.name("support_start_date")).sendKeys(StartDate);
				
				driver.findElement(By.name("support_end_date")).clear();
				driver.findElement(By.name("support_end_date")).sendKeys(EndDate);
				 driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				 
				 
				 //verify
				String StartDate1 = driver.findElement(By.id("dtlview_Support Start Date")).getText();
				if(StartDate1.equals(StartDate))
				{
					System.out.println("Pass");
				}
				else {
					System.out.println("FAIL");
				}
				String EndDate1 = driver.findElement(By.id("dtlview_Support End Date")).getText();
				if(EndDate1.equals(EndDate))
				{
					System.out.println("Pass");
				}
				else {
					System.out.println("FAIL");
				}
			driver.quit();	
	}

}
