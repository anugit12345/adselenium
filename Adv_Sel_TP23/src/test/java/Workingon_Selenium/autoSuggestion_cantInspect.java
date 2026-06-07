package Workingon_Selenium;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class autoSuggestion_cantInspect {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.flipkart.com/");
driver.findElement(By.xpath("//input[@name='q']")).sendKeys("puma");
Thread.sleep(2000);
driver.findElement(By.xpath("(//span[contains(text(),'puma')])[4]")).click();

	}

}
