package practice_package;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadDataFromPropertyFileTest {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		//get the java represention object of physical file
FileInputStream fis= new FileInputStream(".\\src\\test\\resources\\commonData.properties‪‪");
//usig properties class load all the keys
Properties pObj=new Properties();
pObj.load(fis);
//get the values based on key
System.out.println(pObj.getProperty("Browser"));

	}
}

