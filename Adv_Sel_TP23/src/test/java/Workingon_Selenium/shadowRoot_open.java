package Workingon_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class shadowRoot_open {

	public static void main(String[] args) throws Exception 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/audio?sublist=0&scenario=1");
		Thread.sleep(2000);
	    driver.findElement(By.xpath("//section[.='Shadow Root Elements']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//section[.='Shadow Root']")).click();
	    Thread.sleep(2000);
	    SearchContext shadow_host = driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
	    shadow_host.findElement(By.cssSelector("input[type='text']")).sendKeys("Anusha");
	}

}
