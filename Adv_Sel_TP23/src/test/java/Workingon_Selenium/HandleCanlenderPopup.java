package Workingon_Selenium;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class HandleCanlenderPopup {
@Test
public void handleCalender_test() throws InterruptedException
{
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.manage().window().maximize();
	driver.get("https://www.redbus.in/");
	
	Thread.sleep(2000);
	driver.findElement(By.xpath("//div[@class='dojWrapper___cfd382']/span")).click();
	driver.findElement(By.xpath("//span[.='31']")).click();
	
}
@Test
public void GoIbiBoTest()
{
	String MonthAndYear="November 2025";
	String Date="11";
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--disable-Notifications");
	WebDriver driver=new ChromeDriver(options);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.manage().window().maximize();
	driver.get("https://www.goibibo.com/");
	
	driver.findElement(By.xpath("//span[@class='logSprite icClose']")).click();
	driver.findElement(By.xpath("//span[.='Departure']")).click();
	for(;;) {
		try {
	
	driver.findElement(By.xpath("//div[.='"+MonthAndYear+"']/ancestor::div[@class='DayPicker-Month']"
			+ "/descendant::p[.='"+Date+"']"))
	.click();
		}catch (Exception e) {
			// TODO: handle exception
		}
driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();

}

}

@Test
public void IRCTC() throws InterruptedException
{
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--disable-Notifications");
	WebDriver driver=new ChromeDriver(options);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.manage().window().maximize();
	driver.get("https://www.irctc.co.in/nget/train-search");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
	
//	 WebElement fromele = driver.findElement(By.xpath("//input[@role='searchbox']"));
//	 fromele.click();
	
	
}
}
