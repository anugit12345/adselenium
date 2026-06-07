package Workingon_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToFrameByIndex {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("file:///C:/Users/anush/Desktop/Iframe.html");
Thread.sleep(2000);
driver.switchTo().frame(0);
driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
driver.findElement(By.xpath("//input[@type='submit']")).click();
//Switch back to main page
driver.switchTo().defaultContent();
driver.findElement(By.linkText("Google")).click();
Thread.sleep(2000);
driver.quit();
}

}
