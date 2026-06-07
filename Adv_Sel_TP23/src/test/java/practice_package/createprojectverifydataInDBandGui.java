package practice_package;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import com.mysql.jdbc.Driver;

public class createprojectverifydataInDBandGui {

	public static void main(String[] args) throws InterruptedException, Exception {
		// TODO Auto-generated method stub
//create project in guI
		String projectName="Tch4_t23";
		WebDriver driver=new ChromeDriver();
		driver.get("http://49.249.28.218:8091/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[.='Sign in']")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//a[.='Projects']")).click();
		
		driver.findElement(By.xpath("//span[.='Create Project']")).click();
		
		driver.findElement(By.name("projectName")).sendKeys(projectName);
		driver.findElement(By.name("createdBy")).sendKeys("Anusha");
		
	
		Select s=new Select(driver.findElement(By.xpath("(//select[@name='status'])[2]")));
		Thread.sleep(2000);
		s.selectByIndex(1);
		driver.findElement(By.xpath("//input[@value='Add Project']")).click();
		
		//verify the project in DB
		boolean flag=false;
		Driver driverRef = new Driver();
		DriverManager.registerDriver(driverRef);

		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root@%", "root");

		System.out.println("done");

		Statement stat = conn.createStatement();
		ResultSet resultset = stat.executeQuery("select * from project");
	
		while(resultset.next())
		{
			String actProjectName=resultset.getString(4);

			if(projectName.equals(actProjectName))
			{
				flag=true;
				System.out.println(projectName + "is available DB=pass");
			}
		}
		if(flag==false)
		{
		System.out.println(projectName + "is not avilable DB=fail");
		}
		conn.close();
			}

	}


