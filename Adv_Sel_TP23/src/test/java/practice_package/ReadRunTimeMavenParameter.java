package practice_package;

import org.testng.annotations.Test;

public class ReadRunTimeMavenParameter//how to recvice maven parameter from cmd
{

	@Test
	public void runtimeparameterTest()
	{
		String BROWSER = System.getProperty("browser");
		String URL = System.getProperty("url");
		String USERNAME=System.getProperty("username");
		String PASSWORD=System.getProperty("password");
		System.out.println("Env DAta==Url"+URL);
		System.out.println("Browser DAta==Url"+BROWSER);
		System.out.println("Username DAta==Url"+USERNAME);
		System.out.println("Password DAta==Url"+PASSWORD);
	}
}
