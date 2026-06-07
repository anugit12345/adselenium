package Practice_ContactTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateContact_test {

	public static void main(String[] args) throws IOException {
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
					  
					  //step:4 enter details and create org
					  driver.findElement(By.name("lastname")).sendKeys(LastName);
					  driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
					  
					  
					  //verify
					 String actLastName = driver.findElement(By.id("dtlview_Last Name")).getText();
					 if(actLastName.contains(actLastName))
					 {
						 System.out.println(LastName + "is entered==PASS");
					 }
					 else {
						 System.out.println(LastName + "is entered==FAIL");
					 }
driver.quit();
	}

}
