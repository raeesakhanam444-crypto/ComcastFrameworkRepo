package com.comcast.crm.generic.databaseUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class DataBaseUtility {
	Connection con; // we have to declare it globally because we are going to close the DB in
					// another method; if you declare that locally you cannot close;
	// you cannot access out side this method if it is local

	public void getDBconnection(String url, String username, String password) throws SQLException {
		// we have to keep in try and catch block because connection may happen can't
		// happen
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			con = DriverManager.getConnection(url, username, password); // this connection comes from sql package
		} catch (Exception e) {

		}

	}

	public void getConnection() throws SQLException {
		// we have to keep in try and catch block because connection may happen can't
		// happen
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/projects", "root", "Raeesa@123"); // this
																												// connection
																												// comes
																												// from
																												// sql
																												// package
		} catch (Exception e) {

		}

	}

	public void closeDBconnection() throws SQLException {
		try {
			con.close();
		} catch (Exception e) {

		}
	}

	public ResultSet executeConSelectQuery(String query) throws SQLException {
		// now we want to return the object back to it's test writer so make void to
		// result
		ResultSet result = null;
		try {
			Statement stat = con.createStatement();
			result = stat.executeQuery(query); // if it is one or 1000 rows it will be return in result object
		} catch (Exception e) {

		}
		return result;
	}

	public int executeNonSelectQuery(String query) {
		int result = 0;
		try {
			Statement stat = con.createStatement();
			result = stat.executeUpdate(query);
		} catch (Exception e) {

		}
		return result;
	}
}
