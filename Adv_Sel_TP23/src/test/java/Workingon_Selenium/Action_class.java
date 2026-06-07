package Workingon_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action_class
{
public static void main(String[]args)
{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Actions act= new Actions(driver);
	act.moveToElement(driver.findElement(By.xpath("//a[contains(text(),'Computers')]")));
	
}
}
