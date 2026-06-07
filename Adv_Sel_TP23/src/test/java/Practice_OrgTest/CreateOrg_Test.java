package Practice_OrgTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateOrg_Test {

	public static void main(String[] args) throws Throwable {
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
				  Row row = sheet.getRow(4); 
				  String orgName =row.getCell(2).toString()+randomInt;
				  String Industry=row.getCell(3).toString();
				  String type=row.getCell(4).toString();
				  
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
				  //step4:enter all  the details and create new organization
				  driver.findElement(By.name("accountname")).sendKeys(orgName);
				  driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				  
				  //verify header msg Expected result
				 String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				 if(headerInfo.contains(orgName))
				 {
					 System.out.println(orgName+ "is created==PASS");
				 }
				 else {
					 System.out.println(orgName+ "is not created==FAIL");
				 }
				 //verify header orgName info Expected Result
				 String actOrgName = driver.findElement(By.id("dtlview_Organization Name")).getText();
				 if(actOrgName.equals(orgName))
				 {
					 System.out.println(orgName+ "is created==PASS");
				 }
				 else {
					 System.out.println(orgName+ "is not created==FAIL");
				 }
				
					 
				 }
				 			  
	}
