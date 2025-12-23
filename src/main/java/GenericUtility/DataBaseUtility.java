package GenericUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class DataBaseUtility {
	
	public Connection con;
	
	public Connection connectToDatabase(String url, String username, String password) throws SQLException
	{
		Driver dobj=new Driver();
		
		DriverManager.registerDriver(dobj);
		
		con=DriverManager.getConnection(url,username,password);
		return con;
	}
	
	public Connection connectToDatabase() throws SQLException
	{
		Driver dobj=new Driver();
		
		DriverManager.registerDriver(dobj);
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/qsp","root","tiger");
	  //Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/my_project","root","root");

		return con;
	}
	
  public ResultSet fetchDataFromDatabase(String query) throws SQLException {
	  Statement stat=con.createStatement();
	  ResultSet result = stat.executeQuery(query);
	  return result;
  }
  
  public int updateDataToDatabase(String query) throws SQLException {
	  Statement stat=con.createStatement();
	   int result = stat.executeUpdate(query);
	   return result;
  }
  
  public void closeDatabaseConnection() throws SQLException {
	 // con.close();
  }

}
