package Practice_OrgTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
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

public class CreateOrgWithPhoneNumber {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		  FileInputStream fis = new
				  FileInputStream("C:\\Users\\anush\\Desktop\\commondata.properties");
				  Properties pobj=new Properties(); pobj.load(fis);
				 
				 
				
				String BROWSER = pobj.getProperty("browser");
				String URL = pobj.getProperty("url");
				String USERNAME= pobj.getProperty("username");
				String PASSWORD= pobj.getProperty("password");
				
				
				Random random=new Random();
				int randomInt=random.nextInt(1000);
				//System.out.println("randomInt");
				
				FileInputStream fis1 = new  FileInputStream("C:\\Users\\anush\\Desktop\\Data\\TestData.xlsx");
				  Workbook wb = WorkbookFactory.create(fis1); 
				  Sheet sheet = wb.getSheet("org");
				  Row row = sheet.getRow(7); 
				  String orgName =row.getCell(2).toString()+randomInt;
				  String phoneNumber=row.getCell(3).getStringCellValue();
				  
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
				  
				//step2:navigate to organization module
				  driver.findElement(By.linkText("Organizations")).click();
				  
				  //step3:click on create organization button
				  driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
				  
				  //enter all details & create new Organize
				  driver.findElement(By.name("accountname")).sendKeys(orgName);
				  driver.findElement(By.id("phone")).sendKeys(phoneNumber);
				  
				  driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				  
							  
				
				
				//verify Header Phonenumber info expected result
				String actPhoneNumber=driver.findElement(By.id("dtlview_Phone")).getText();
				if(actPhoneNumber.equals(phoneNumber))
				{
					System.out.println(phoneNumber + "is created==PASS");
				}
				else
				{
					System.out.println(phoneNumber + "is not created==FAIL");
					
				}
				  
			
				  driver.quit();
	}
	}
