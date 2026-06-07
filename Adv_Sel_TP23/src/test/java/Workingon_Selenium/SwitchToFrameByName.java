package Workingon_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToFrameByName {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("file:///C:/Users/anush/Desktop/Iframe.html");
driver.switchTo().frame("farme1");
driver.findElement(By.linkText("Register")).click();
Thread.sleep(2000);
driver.switchTo().parentFrame();
driver.findElement(By.linkText("Google")).click();
Thread.sleep(2000);
driver.quit();
	}

}
