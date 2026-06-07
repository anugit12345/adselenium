package Workingon_Selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Simple_AlertPopUp {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://demowebshop.tricentis.com/");
driver.findElement(By.xpath("//input[@type='submit']")).click();
Thread.sleep(2000);
Alert ale = driver.switchTo().alert();
ale.accept();
Thread.sleep(2000);
driver.quit();
	}

}
