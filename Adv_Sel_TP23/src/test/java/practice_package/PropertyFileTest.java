package practice_package;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class PropertyFileTest {

	public static void main(String[] args) throws Throwable {
		
	FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\commonData.properties");
	Properties pLib = new Properties();
	pLib.load(fis);
String BROWSER = pLib.getProperty("browser");
	System.out.println(BROWSER);
	
	
	
	}
}
