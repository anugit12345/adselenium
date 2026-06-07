package practice_package;

import java.sql.Connection;


import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class SelectQuerry_jdbc {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
//step1:load/register the database driver
		Driver driverRef = new Driver();
		DriverManager.registerDriver(driverRef);
		//step:2 coonect to database
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root", "root");
		System.out.println("done");
		//step3:create sql stament
		Statement stat = conn.createStatement();
		
		//step:4 execute selectQueey and get result
		ResultSet resultset = stat.executeQuery("select * from project");
		while(resultset.next())
		{
			System.out.println(resultset.getString(1));
		
		}
		//step5:close the connection
		
		conn.close();
	}

}
