package GenericUtility;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

import com.mysql.jdbc.Driver;

public class JsonFileUtility {
	
   @Test
	
	public void fetchDataFromJsonfile() throws FileNotFoundException, IOException, ParseException {
		
	   //Convert physical json file to java object
		JSONParser jsp=new JSONParser();
		
		Object obj = jsp.parse(new FileReader("./src/test/resources/VtigerCMData.json"));
		
		//From java obj to json obj
		JSONObject js=(JSONObject)obj;
		System.out.println(js.get("password"));
		
		String data=js.get("timeouts").toString();
		System.out.println(js.get("timeouts"));
		System.out.println(data);
		
	}
   
   @Test
	public void databasse() throws SQLException {
		
		//instance of driving
		Driver driver=new Driver();
		
		//register the driver
		DriverManager.registerDriver(driver);
		
		//connect with database
		 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/my_project","root","root");
		 
		 
		 //create a statement
		  Statement stat = con.createStatement();
		  
		  //Execute the query to fetch data 
		ResultSet result = stat.executeQuery("select * from employees;");
		  
		  while(result.next()) {
			  String data=result.getString(1)+"\t"+result.getString(2)+"\t"+result.getString(3)+"\t"+result.getString(4);
			  System.out.println(data);
			 
			
		  }

   }

}

