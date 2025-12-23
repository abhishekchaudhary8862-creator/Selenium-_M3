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
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class CreateOrganizationWithIndustryAndTypeTest {
	
	@Test
	public void createorgwithIndustryAndTypeTest() throws InterruptedException {
		
		//Open to the browser
		Scanner sc=new Scanner(System.in);
		  System.out.println("please enter the browser name");
		      String browser=sc.next();
		      
		//String browser="Edge";
		      String orgname="org";
	    int orgnaml=hashCode();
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
		driver.findElement(By.name("accountname")).sendKeys(orgname);
		
		//Identify the Industry dropdown field and select the value by using select class value method
		WebElement Industry=driver.findElement(By.name("industry"));
		Select s=new Select(Industry);
		s.selectByValue("Banking");
		
		//Identify the Type drop down field select the value by using select class Index method
		WebElement type=driver.findElement(By.name("accounttype"));
		Select s1=new Select(type);
		s1.selectByValue("Competitor");
		
		
//		click on save button
		driver.findElement(By.xpath("//input[@value=\"  Save  \"]")).click();
		
//		Validate organization name
	  WebElement vname=driver.findElement(By.xpath("//span[contains(text(),'Organization Information')]"));
	  
	  if(vname.getText().contains(orgname)) {
		  System.out.println("org added sucessfully test pass");
	  }
	  else {
		  System.out.println("org not added sucessfully test failed");
	  }
	  
	  //Validate Industry
	  WebElement vIndustry=driver.findElement(By.id("dtlview_Industry"));
	  
	  if(vIndustry.getText().contains("Banking")) {
		  System.out.println("org added sucessfully with Industry test pass");
	  }
	  else {
		  System.out.println("org not added sucessfully with Industry test failed");
	  }
	  
	  //Validate Type
	  WebElement vtype=driver.findElement(By.id("dtlview_Type"));
	  
	  if(vtype.getText().contains("Competitor")) {
		  System.out.println("org added sucessfully with type test pass");
	  }
	  else {
		  System.out.println("org not added sucessfully with type test failed");
	  }
	  
	  
//		Click on  organization tab
		driver.findElement(By.linkText("Organizations")).click();

//		Select the Organization & Click on 'Del' button
		driver.findElement(By.xpath("(//a[text()='"+orgname+"'])[2]/ancestor::tr[@bgcolor=\"white\"]/descendant::a[text()='del']")).click();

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
