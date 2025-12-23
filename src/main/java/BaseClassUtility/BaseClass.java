package BaseClassUtility;

import java.io.IOException;
import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import GenericUtility.DataBaseUtility;
import GenericUtility.PropertyFileUtility;
import GenericUtility.WebDriverUtility;
import POMUtility.HomePomPage;
import POMUtility.LoginPompage;

public class BaseClass {
	
	public DataBaseUtility dutil=new DataBaseUtility();
	public PropertyFileUtility putil=new PropertyFileUtility();
	public WebDriverUtility wutil=new WebDriverUtility();
	public WebDriver driver=null;
	public static WebDriver sdriver=null;
	
	//public HomePompage home;
	@BeforeSuite
	public void connectToDataBase() throws SQLException{
		
		Reporter.log("Get Connection with the database",true);
		dutil.connectToDatabase();
	}
	@BeforeTest
	public void configParallelExe() {
		Reporter.log("Configuration of parallel exetuction",true);
	}
	@Parameters("browser")
	@BeforeClass
	public void launchtheBrowser(String browser ) throws IOException {
		
		//String browser=putil.fetchDataFromPropertyFile("browser");
		
		Reporter.log("launch the borwser",true);
		
		if(browser.equals("Chrome")) {
			driver=new ChromeDriver();
		}
		else if(browser.equals("Edge")) {
			driver=new ChromeDriver();
		}
		else if(browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else {
			driver=new ChromeDriver();
		}	
		sdriver=driver;
		
	}
	@BeforeMethod
	public void login() throws IOException {
		String browser = putil.fetchDataFromPropertyFile("browser");
		String url = putil.fetchDataFromPropertyFile("url");
		String username = putil.fetchDataFromPropertyFile("username");
		String password = putil.fetchDataFromPropertyFile("password");
		String timeouts = putil.fetchDataFromPropertyFile("timeouts");

	 wutil.maximizeTheWindow(driver);
	 wutil.waitForAnElement(driver,timeouts);
	 wutil.navigateToApplication(driver,url);
	 Reporter.log("login to the applicaiton", true);
	 
	 LoginPompage l=new LoginPompage(driver);
	 l.login(username, password);
	
	}
	@AfterMethod
	public void logout()
	{
		HomePomPage home=new HomePomPage(driver);
		Reporter.log("Logout from the application",true);
	   wutil.usingMousehover(driver,home.getAdmin());
		home.getSigout();
	}
	@AfterClass
	public void quitTheBrowser(){
		Reporter.log("Quit the Browser",true);
		wutil.qutiTheBrowser(driver);
	}
	@AfterTest
	public void closeParallelExe() {
		Reporter.log("Close parallel Execution", true);
	}
	
		@AfterSuite
	public void disconnectWithDatabase() throws SQLException {
		Reporter.log("Disconnect with the Databae",true);
		dutil.closeDatabaseConnection();
	}
}
