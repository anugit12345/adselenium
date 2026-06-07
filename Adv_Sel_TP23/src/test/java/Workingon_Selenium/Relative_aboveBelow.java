package Workingon_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Relative_aboveBelow {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://demowebshop.tricentis.com/");
Thread.sleep(2000);
//driver.findElement(RelativeLocator.with(By.id("pollanswers-1")).above(By.id("pollanswers-2"))).click();
//driver.findElement(RelativeLocator.with(By.id("pollanswers-2")).below(By.id("pollanswers-1"))).click();
//click on Register link using near loctaor
driver.findElement(RelativeLocator.with(By.tagName("a")).near(By.linkText("Log in"))).click();
Thread.sleep(2000);
driver.quit();
	}

}
