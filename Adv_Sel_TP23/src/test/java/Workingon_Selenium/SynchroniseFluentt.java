package Workingon_Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class SynchroniseFluentt {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://demowebshop.tricentis.com/");
WebElement search_txt=driver.findElement(By.id("small-searchterms"));
//fluent Wait
FluentWait wait =new FluentWait(driver);
wait.pollingEvery(Duration.ofSeconds(1));
wait.withTimeout(Duration.ofSeconds(15));
wait.until(ExpectedConditions.visibilityOf(search_txt));
Thread.sleep(2000);
search_txt.sendKeys("mobiles");
Thread.sleep(2000);
driver.quit();

	}

}
