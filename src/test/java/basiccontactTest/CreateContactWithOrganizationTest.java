package basiccontactTest;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class CreateContactWithOrganizationTest {
	
	@Test
	public void createContactwithorgTest() throws InterruptedException {
		
//		Open to the browser
		String browser="Edge";
		String orgname="Amazon";
		String lastname="selname";
		
		WebDriver driver=null;
		
		if(browser.equals("Chrome")) {
			driver=new ChromeDriver();
		}
		else if(browser.equals("Edge")) {
			driver=new EdgeDriver();
		}
		else if(browser.equals("Firefox")) {
			driver=new FirefoxDriver();
		}
		else
		{
			driver=new ChromeDriver();
		}
		
		
		
//		Maximize
		driver.manage().window().maximize();
		
//		Implicite waitt
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		Navigate to an application
		driver.get("http://localhost:8888/");
		
		String parentwid=driver.getWindowHandle();
		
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
		
//		click on save button
		driver.findElement(By.xpath("//input[@value=\"  Save  \"]")).click();
		
		//refresh the webpage
		driver.navigate().refresh();
		
//		Click on the contact tab
		driver.findElement(By.linkText("Contacts")).click();
		
//		Click on the Contact + icon
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();

//		Enter Name in LastName field
		driver.findElement(By.name("lastname")).sendKeys(lastname);
		
//		In organization filed click on the + icon
		driver.findElement(By.xpath("(//img[@src='themes/softed/images/select.gif'])[1]")).click();
		
//		Switch the driver control to new window
//		In the search bar enter the organization name and click on the search button

		Set<String> wid = driver.getWindowHandles();
		
		for (String s : wid) {
			driver.switchTo().window(s);
			
			if(driver.getCurrentUrl().equals("http://localhost:8888/index.php?module=Accounts&action=Popup&popuptype=specific_contact_account_address&form=TasksEditView&form_submit=false&fromlink=&recordid="))
			{
				driver.findElement(By.id("search_txt")).sendKeys(orgname);
				driver.findElement(By.name("search")).click();
				driver.findElement(By.linkText(orgname)).click();
				break;
			}
		}
//		Switch  the driver control to main page"
		driver.switchTo().window(parentwid);
		//In the contact infromation tab click on the save button
		driver.findElement(By.xpath("//input[@value='  Save  ']")).click();
//		Validate
		WebElement	cotname=driver.findElement(By.xpath("//span[contains(text(),'Contact Information')]"));
		 
		 if(cotname.getText().contains(lastname)) {
			 System.out.println("Contact added sucessfully and Test pass");
		 }
		 else
		 {
			 System.out.println("Contact doesn't added and test fail");
		 }
//		Click on the contact tab
		driver.findElement(By.linkText("Contacts")).click();

		 
//		Select the Contact & Click on Del button
		driver.findElement(By.xpath("//a[text()='"+orgname+"']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']")).click();

		Thread.sleep(2000);
//		Handel alert popup
		driver.switchTo().alert().accept();
//		Mouse hover on admin icon
		  WebElement reg=driver.findElement(By.xpath("//img[contains(@src,'user')]"));
		Actions act=new Actions(driver);
		act.moveToElement(reg).perform();
		
//		 Click on sigout link
		  driver.findElement(By.linkText("Sign Out")).click();

		  

	}

}
