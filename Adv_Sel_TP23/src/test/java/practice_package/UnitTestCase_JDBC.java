package practice_package;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import org.testng.annotations.Test;

import com.mysql.jdbc.Driver;

public class UnitTestCase_JDBC {

	@Test
	public void projectCheck() throws Throwable
	{
String expectedProjectName="Vi_hassan1";
boolean flag=false;

Driver driverRef = new Driver();
DriverManager.registerDriver(driverRef);

Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root", "root");

System.out.println("done");

Statement stat = conn.createStatement();
ResultSet resultset = stat.executeQuery("select * from project");
while(resultset.next())
{
	String actProjectName=resultset.getString(4);
	if(expectedProjectName.equals(actProjectName))
	{
		flag=true;
		System.out.println(expectedProjectName + "is available");
	}
}
if(flag=false)
{
System.out.println(expectedProjectName + "is not avilable");
}
conn.close();
	}

}
