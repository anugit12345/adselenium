package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class crickbuzz_OdiTest {
@Test
public void odipalyaerrating()
{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.cricbuzz.com/");
	Actions act=new Actions(driver);
	WebElement ele = driver.findElement(By.xpath("//div[@id='rankingDropDown']"));
	ele.click();
	driver.findElement(By.xpath("//a[@id='batsmen-odis-tab']")).click();
	List<WebElement> ranking = driver.findElements(By.xpath("//div[.='784']//.././div[2]/div[2]//a[.='Shubman Gill']//following-sibling::div//..//..//../div[3]"));
	for(WebElement rank:ranking)
	{
		String price = rank.getText();
		System.out.println(price);
	}

	
	
}
}
