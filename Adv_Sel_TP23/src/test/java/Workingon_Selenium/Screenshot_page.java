package Workingon_Selenium;

import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot_page {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://demowebshop.tricentis.com/");

TakesScreenshot ts=(TakesScreenshot)driver;
//temprory location
File temp = ts.getScreenshotAs(OutputType.FILE);
	
//permnentLoaction

File perm = new File("./Screenshots/Homepage.png");
FileHandler.copy(temp, perm);
//driver.close();

System.out.println("Home page Lunched");
driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
Thread.sleep(2000);
driver.findElement(By.id("small-searchterms")).click();

//screenshot after clicking on search

File temp1 = ts.getScreenshotAs(OutputType.FILE);
File perm1 = new File("./Screenshots.searchpage.png");
FileHandler.copy(temp1, perm1);

driver.close();
	}

}
