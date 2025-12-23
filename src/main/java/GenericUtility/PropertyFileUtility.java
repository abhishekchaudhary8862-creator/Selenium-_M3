package GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileUtility {
	
	//Fetch data from Property file
	public String fetchDataFromPropertyFile(String key) throws IOException {
		
		//Convert the PropertyFile(Physical) file into Java
		FileInputStream fis=new FileInputStream("./src/test/resources/VtigerCommonData.properties");
		Properties p=new Properties();
		p.load(fis);
		String value=p.getProperty(key);
		return value;
		
		
	}

	//Write databack to 
	

}
