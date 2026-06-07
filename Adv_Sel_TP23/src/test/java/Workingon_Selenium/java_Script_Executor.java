package Workingon_Selenium;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class java_Script_Executor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://demowebshop.tricentis.com/");
JavascriptExecutor js=(JavascriptExecutor)driver;
js.executeScript("document.getElementById('small-searchterms').value='mobile';");

	}

}
