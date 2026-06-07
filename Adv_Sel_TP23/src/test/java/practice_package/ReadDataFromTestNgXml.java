package practice_package;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class ReadDataFromTestNgXml {

	@Test
	public void sampleTset(XmlTest test)
	{
		System.out.println(test.getParameter("Browser"));
		System.out.println(test.getParameter("url"));
		System.out.println(test.getParameter("username"));
		System.out.println(test.getParameter("password"));
	}

}
