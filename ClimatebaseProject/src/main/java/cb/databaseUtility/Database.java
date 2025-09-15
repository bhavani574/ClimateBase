package cb.databaseUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class Database {
	Connection con;// generic

	public void getDbconnection(String url, String username, String password) throws SQLException {
		Driver driver = new Driver();
		DriverManager.registerDriver(driver);
		try {
			con = DriverManager.getConnection(url, username, password);
		} catch (Exception e) {

		}
	}

	public void getDbconnection() throws SQLException {// particular project
		Driver driver = new Driver();
		DriverManager.registerDriver(driver);
		try {
			con = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root", "root");
		} catch (Exception e) {

		}
	}

	public void closeDbconnection() throws SQLException {
		try {
			con.close();
		} catch (Exception e) {
		}
	}

	public ResultSet executeSelectQuery(String query) throws Throwable {
		ResultSet result = null;
		try {
			Statement stat = con.createStatement();
			result = stat.executeQuery(query);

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
