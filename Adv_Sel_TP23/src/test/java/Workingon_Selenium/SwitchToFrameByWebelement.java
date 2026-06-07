package Workingon_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToFrameByWebelement {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("file:///C:/Users/anush/Desktop/Iframe.html");
driver.switchTo().frame(driver.findElement(By.id("FR1")));
Thread.sleep(2000);
driver.findElement(By.id("newsletter-email")).sendKeys("anu@gmail.com");
Thread.sleep(2000);
driver.findElement(By.id("newsletter-subscribe-button")).click();
Thread.sleep(2000);
driver.quit();
	}

}
