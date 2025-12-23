package basiccontactTest;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import GenericUtility.PropertyFileUtility;

public class CreateContactWithSupportDateTest {

	@Test
	public void createConwithSupportDateTest() throws InterruptedException, IOException {
		
		String browser = "chrome";
		String cont = "test01";

//		Open to the browser
		WebDriver driver = null;

		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		}

		else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}

//		Maximize the window
		driver.manage().window().maximize();

//		Implicite waitt
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//		Navigate to an application
		driver.get("http://localhost:8888/");

//		login--User name & password click on register button
		// Identify the User name text field and pass the text
		driver.findElement(By.name("user_name")).sendKeys("admin");

		// Identify the password text field and pass the text
		driver.findElement(By.name("user_password")).sendKeys("root");

		// Idntify the login button
		driver.findElement(By.id("submitButton")).click();
//		Click on the contact tab
		driver.findElement(By.linkText("Contacts")).click();

//		Click on the Contact + icon
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();

//		"Fill Name in lastName field and
		driver.findElement(By.name("lastname")).sendKeys(cont);

		// Generate todays date
		Date dobj = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
		String startdate = sim.format(dobj);
		System.out.println(startdate);

		// Identify Start date TF and pass the date
		WebElement startdateTF = driver.findElement(By.name("support_start_date"));
		startdateTF.clear();
		startdateTF.sendKeys(startdate);

		// Generate date after 30 days
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 20);
		String enddate = sim.format(cal.getTime());
		System.out.println(enddate);

		// Identify End date TF and pass the Date
		WebElement enddateTF = driver.findElement(By.name("support_end_date"));
		enddateTF.clear();
		enddateTF.sendKeys(enddate);

		// By using calender popup selecting the data

//		driver.findElement(By.id("jscal_trigger_support_start_date")).click();
//		Thread.sleep(3000);
//
//		driver.findElement(By.xpath("(//td[text()='November, 2025']/../../../tbody/tr/td[text()='3'])[1]")).click();
//		
//		Thread.sleep(3000);

//	  Enter End Date in Support LastDate
//		WebElement edate = driver.findElement(By.name("support_end_date"));
//		edate.clear();
//		Thread.sleep(3000);
//		edate.sendKeys("2025/12/20");

//	   click on the save button"
		driver.findElement(By.xpath("//input[@value='  Save  ']")).click();

//	  Validate organization name
		WebElement cotname = driver.findElement(By.xpath("//span[contains(text(),'Contact Information')]"));

		if (cotname.getText().contains(cont)) {
			System.out.println("Contact added sucessfully and Test pass");
		} else {
			System.out.println("Contact doesn't added and test fail");
		}

//	  Validate organization StartSupportdate
		WebElement vstartdate = driver.findElement(By.id("mouseArea_Support Start Date"));

		if (vstartdate.getText().contains(startdate)) {
			System.out.println("Contact added sucessfully and Test pass");
		} else {
			System.out.println("Contact doesn't added with startdate and test fail");
		}

//	  Validate organization Endsupportdate
		WebElement venddate = driver.findElement(By.id("mouseArea_Support End Date"));

		if (venddate.getText().contains(enddate)) {
			System.out.println("Contact added sucessfully and Test pass");
		} else {
			System.out.println("Contact doesn't  added with enddate and test fail");
		}
//	  Click on  contact tab
		driver.findElement(By.linkText("Contacts")).click();

//	  Select the contact
		driver.findElement(By.linkText(cont)).click();

		// Click on 'Delete' button
		driver.findElement(By.xpath("//input[@value='Delete']")).click();

		Thread.sleep(3000);

//	  Handle alert popup
		driver.switchTo().alert().accept();

//	  Mouse hover on admin icon 
		WebElement reg = driver.findElement(By.xpath("//img[contains(@src,'user')]"));
		Actions act = new Actions(driver);
		act.moveToElement(reg).perform();

//	  Click on Administrator and Click on sigout link
		driver.findElement(By.linkText("Sign Out")).click();

		// Close the browser
		driver.quit();

	}


}
