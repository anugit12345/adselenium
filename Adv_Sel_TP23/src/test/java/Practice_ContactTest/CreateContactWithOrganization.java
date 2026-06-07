package Practice_ContactTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateContactWithOrganization {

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
				  Row row = sheet.getRow(7); 
				  String orgName =row.getCell(2).toString()+randomInt;
				  String ContcatLastName=row.getCell(3).getStringCellValue();
			
				  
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
				  
				  driver.findElement(By.xpath("//a[.='Organizations']")).click();
				  driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
				  //step4:enter all  the details and create new organization
				  driver.findElement(By.name("accountname")).sendKeys(orgName);
				  driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				  
				  
				  //verify expected result
				  String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
					 if(headerInfo.contains(orgName))
					 {
						 System.out.println(orgName+ "is created==PASS");
					 }
					 else {
						 System.out.println(orgName+ "is not created==FAIL");
					 }
				  //navigate to contact module
				  driver.findElement(By.linkText("Contacts")).click();
				  
				  driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
				  
				  //step:4 enter details and create org
				  driver.findElement(By.name("lastname")).sendKeys(ContcatLastName);
				  driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
				  
				  //Switch to child WIndow
				  
				  Set<String> set = driver.getWindowHandles();
				  Iterator<String> it = set.iterator();
				  
				  while(it.hasNext())
				  {
					  String windowId = it.next();
					  driver.switchTo().window(windowId);
					  
					  String actUrl=driver.getCurrentUrl();
					  if(actUrl.contains("module=Accounts"))
					  {
						  break;
					  }
				  }
				  driver.findElement(By.id("search_txt")).sendKeys(orgName);
				  driver.findElement(By.name("search")).click();
				  driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
				  
				  //switch to parent window
				  Set<String> set1 = driver.getWindowHandles();
				  Iterator<String> it1 = set1.iterator();
				  
				  while(it1.hasNext())
				  {
					  String windowId = it1.next();
					  driver.switchTo().window(windowId);
					  
					  String actUrl=driver.getCurrentUrl();
					  if(actUrl.contains("module=Contacts"))
					  {
						  break;
					  }
				  }
				  driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				  
				  
				  
				  //verify Header Phone number info Expected Result
				   headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
					 if(headerInfo.contains(ContcatLastName))
					 {
						 System.out.println(ContcatLastName+ "is created==PASS");
					 }
					 else {
						 System.out.println(ContcatLastName+ "is not created==FAIL");
					 }
					 //verify header orgName info Expected Result
					 String actOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
					 if(actOrgName.contains(orgName))
					 {
						 System.out.println(orgName+ "is created==PASS");
					 }
					 else {
						 System.out.println(orgName+ "is not created==FAIL");
					 }
				
driver.quit();
}
	}

