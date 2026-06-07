package practice_package;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class UsingTryCatch_jdbc
{
	public void main(String[]args) throws SQLException
	{
Connection conn=null;
try {
	Driver driverRef = new Driver();
	DriverManager.registerDriver(driverRef);

	 conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root", "root");

	System.out.println("done");

	Statement stat = conn.createStatement();
	
		ResultSet resultset = stat.executeQuery("select * from project");
		while(resultset.next())
		{
			System.out.println(resultset.getString(1));
		
		}
}
		catch (Exception e) {
			// TODO: handle exception
		}
	
finally {
	conn.close();
}
	
	

		}

	}
