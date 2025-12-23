package basiccontactTest;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import GenericUtility.ExcelFileUtility;

public class CreateContactTest {
	
	
	@Test
	public void creatConTest() throws InterruptedException, EncryptedDocumentException, IOException {
		
	String browser="chrome";
	String conname="srikar";
	
	
//	Open to the browser
	WebDriver driver=null;
	
	if(browser.equals("chrome")) {
		driver=new ChromeDriver();
	}
	
	else if (browser.equals("edge"))
	{
		driver=new EdgeDriver();
	}
	else if (browser.equals("firefox"))
	{
		driver=new FirefoxDriver();
	}
	else 	{
		driver=new ChromeDriver();
	}
	
//	Maximize the window
	driver.manage().window().maximize();
	
	
//	Implicite waitt
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
//	Navigate to an application
	driver.get("http://localhost:8888/");
	
//	login--User name & password click on register button
	//Identify the User name text field and pass the text 
	driver.findElement(By.name("user_name")).sendKeys("admin");
	
	//Identify the password text field and pass the text
	driver.findElement(By.name("user_password")).sendKeys("root");
	
	//Idntify the login button
	driver.findElement(By.id("submitButton")).click();
	
	
//	Click on the contact tab
	driver.findElement(By.linkText("Contacts")).click();
	
//	Click on the Contact + icon
	driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
	
//	"Fill Name in lastName field and
	driver.findElement(By.name("lastname")).sendKeys(conname);
	
	
//	 click on the save button"
	driver.findElement(By.xpath("//input[@type='submit']")).click();
	
//	Validate
	WebElement verifyconname = driver.findElement(By.xpath("//span[contains(text(),'Contact Information')]"));
	
	if(verifyconname.getText().contains(conname)) {
		System.out.println("Create Contact Test pass");
	}
	else
	{
		System.out.println("Create Contact Test fail");
	}
	
//	Click on  contact tab
	driver.findElement(By.linkText("Contacts")).click();

//	Select the contact & Click on 'Del' button
	driver.findElement(By.xpath("//a[text()='srikar']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']")).click();
	
	
	Thread.sleep(3000);
	
//	Handle alert popup
	driver.switchTo().alert().accept();
	
//	Mouse hover on admin icon 
	WebElement admin = driver.findElement(By.xpath("//img[contains(@src,'user')]"));
   Actions act=new Actions(driver);
   act.moveToElement(admin).perform();
   
//	Click on Administrator and Click on sigout link 
   driver.findElement(By.linkText("Sign Out")).click();
   
   //close the broswer
   driver.quit();

	}

}
