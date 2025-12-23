package basicorganisationTest;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class CreateOrganizationWithPhoneNumberTest {
	
	@Test
	public void createOrgWithPhoneNumberTest() throws InterruptedException {
		
		//Open to the browser
		Scanner sc=new Scanner(System.in);
		  System.out.println("please enter the browser name");
		      String browser=sc.next();
		      
		//String browser="Edge";
	    String orgnam="omnicom1";
		WebDriver driver=null;
		
		if(browser.contains("Chrome")) {
			driver=new ChromeDriver();
		}
		else if(browser.contains("Edge")) {
			driver=new EdgeDriver();
		}
		else if(browser.contains("firefox")) {
			driver=new FirefoxDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		
		
//		Maximize
		driver.manage().window().maximize();
		
//		Implicite wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		Navigate to an application
		driver.get("http://localhost:8888/index.php?action=index&module=Home");			
		
//		Identify the Username field and pass the texts
		driver.findElement(By.name("user_name")).sendKeys("admin");
		
		//Identify the password field and pass texts
		driver.findElement(By.name("user_password")).sendKeys("root");
		
		//Identify the login button and click on it
		driver.findElement(By.id("submitButton")).click();
		
//		Click on the organization tab
		driver.findElement(By.linkText("Organizations")).click();
		
//		Click on the Organization + icon
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
//		"In Organization Information tab Enter Organization Name and click on save button
		driver.findElement(By.name("accountname")).sendKeys(orgnam);
		
		//Idenfity the PhoneNumber field and pass the number
		driver.findElement(By.id("phone")).sendKeys("040-394849");
		
		Thread.sleep(3000);
		
//		click on save button
		driver.findElement(By.xpath("//input[@value=\"  Save  \"]")).click();
		
//		Validate
	  WebElement vname=driver.findElement(By.xpath("//span[contains(text(),'Organization Information')]"));
	  
	  if(vname.getText().contains(orgnam)) {
		  System.out.println("org added sucessfully test pass");
	  }
	  else {
		  System.out.println("org not added sucessfully test failed");
	  }
	  
//		Validate
	  WebElement vphone=driver.findElement(By.id("mouseArea_Phone"));
	  
	  if(vphone.getText().contains("040-394849")) {
		  System.out.println("org added sucessfully with phoneno test pass");
	  }
	  else {
		  System.out.println("org not added sucessfully with phoneno test failed");
	  }
//		Click on  organization tab
		driver.findElement(By.linkText("Organizations")).click();

//		Select the Organization & Click on 'Del' button
		driver.findElement(By.xpath("(//a[text()='"+orgnam+"'])[2]/ancestor::tr[@bgcolor=\"white\"]/descendant::a[text()='del']")).click();

		Thread.sleep(3000);
		//			Handle alert popup
		driver.switchTo().alert().accept();
//		Mouse hover on admin icon 
		WebElement admin=driver.findElement(By.xpath("//img[contains(@src,'user')]"));
		
		Actions act=new Actions(driver);
		act.moveToElement(admin).perform();
		
//		Click on sigout link
		driver.findElement(By.linkText("Sign Out")).click();
		
		//close the browser
		driver.quit();

	}


}
