package Workingon_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard_Actions {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
  WebDriver driver=new ChromeDriver();
  driver.manage().window().maximize();
  driver.get("https://demowebshop.tricentis.com/");
  Actions act=new Actions(driver);
  //sendkeys()
//WebElement search = driver.findElement(By.id("small-searchterms"));
//act.moveToElement(search).click().sendKeys("mobiles").perform();
 

//KeyUP and KeyDown
  //act.moveToElement(search).click().keyDown(Keys.SHIFT).sendKeys("mobiles").keyUp(Keys.SHIFT).perform();

//Scrollbyamount

  //act.scrollByAmount(0, 500).perform();
  
  //scrolltoelemnt
  
  WebElement myAccount = driver.findElement(By.xpath("//a[.='My account']"));
  act.scrollToElement(myAccount).perform();
  
Thread.sleep(3000);



driver.quit();
	}

}
