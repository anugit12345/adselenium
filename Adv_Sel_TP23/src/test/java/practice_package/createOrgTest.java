package practice_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class createOrgTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new FirefoxDriver();
driver.manage().window().maximize();
driver.get("https://www.facebook.com/");
driver.findElement(By.id("email")).sendKeys("anusha@gmail.com");
driver.findElement(By.id("pass")).sendKeys("Anu@12");
driver.findElement(By.name("login")).click();
driver.quit();
	}

}
