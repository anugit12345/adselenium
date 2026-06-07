package practice_package;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class NonSelect_querry {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		Driver driverRef = new Driver();
		DriverManager.registerDriver(driverRef);
		//step:2 coonect to database
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root", "root");
		System.out.println("done");
		//step3:create sql stament
		Statement stat = conn.createStatement();
		int result = stat.executeUpdate("insert into project values('TY_PR26','Anushay','28/06/2025','Vi_hassan1','created','100')");
		System.out.println(result);
		conn.close();
	}

}
