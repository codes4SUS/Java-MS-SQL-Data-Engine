package com.persistance;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class DBConnection {

	private String connectionURL =	"jdbc:sqlserver://localhost:57940;"
	+ "databaseName=EmployeeDB;user=sa;password=sasasa;"
	+ "encrypt=true;trustServerCertificate=true";
	 
	public Statement getConnection() throws SQLException {
		Connection con = DriverManager.getConnection(connectionURL);

		
		return con.createStatement();
	}

	
}
