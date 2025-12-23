package with_PropertyUtility_ExceUtilityl_contactTest;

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

import com.aventstack.extentreports.Status;

import BaseClassUtility.BaseClass;
import GenericUtility.ExcelFileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.PropertyFileUtility;
import GenericUtility.UtilityObjectClass;
import GenericUtility.WebDriverUtility;
import POMUtility.ContactInfoPomPage;
import POMUtility.ContactPomPage;
import POMUtility.CreateContactPomPage;
import POMUtility.HomePomPage;
import POMUtility.LoginPompage;

public class CreateContactWithSupportDateTest extends BaseClass {

	@Test
	public void createConwithSupportDateTest() throws InterruptedException, IOException {

		// Instance
		UtilityObjectClass.getStest().log(Status.INFO,"");
		JavaUtility jutil = new JavaUtility();
		ExcelFileUtility exeutil = new ExcelFileUtility();
		WebDriverUtility wutil = new WebDriverUtility();

		// Create RandomUtility object
		UtilityObjectClass.getStest().log(Status.INFO,"RandomUtility object is created");
		int randomint = jutil.getRandomNumber();

		// Create object of ExcelUtility to fetch data from excel
		String cont = exeutil.fetchDataFromExcelFile("contact", 7, 2) + randomint;
		// String cont = "test01";

		LoginPompage l = new LoginPompage(driver);
		HomePomPage home = new HomePomPage(driver);

//		Click on the contact tab
		UtilityObjectClass.getStest().log(Status.INFO,"Identify contact tab and Click on it");
		home.getCont_tab();
		// driver.findElement(By.linkText("Contacts")).click();

//		Click on the Contact + icon
		UtilityObjectClass.getStest().log(Status.INFO,"");
		ContactPomPage con = new ContactPomPage(driver);
		con.getPluseicon();

		// driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();

//		"Fill Name in lastName field and
		UtilityObjectClass.getStest().log(Status.INFO,"");
		CreateContactPomPage crtcon = new CreateContactPomPage(driver);
		crtcon.getLastname(cont);
		// driver.findElement(By.name("lastname")).sendKeys(cont);

		// Generate todays date
		UtilityObjectClass.getStest().log(Status.INFO,"");
		String startdate = jutil.fetchTodaysDate();
		System.out.println(startdate);

		// Identify Start date TF and pass the date
		UtilityObjectClass.getStest().log(Status.INFO,"");
		crtcon.getStart_date(startdate);
		// startdateTF.clear();
		// startdateTF.sendKeys(startdate);

		// Generate date after 30 days
		String enddate = jutil.fetchDateAfterGivenDays(25);
		System.out.println(enddate);

		// Identify End date TF and pass the Date
		crtcon.getEnd_date(enddate);
		// enddateTF.clear();
		// enddateTF.sendKeys(enddate);

		Thread.sleep(3000);

//	   click on the save button"
		crtcon.getSavebutton();
		// driver.findElement(By.xpath("//input[@value=' Save ']")).click();

//	  Validate Contact name added successfully 
		UtilityObjectClass.getStest().log(Status.INFO,"Instance is created");
		ContactInfoPomPage coninfo = new ContactInfoPomPage(driver);

		String cotname = coninfo.getVerifyLastname();

		if (cotname.contains(cont)) {
			System.out.println("Contact added sucessfully and Test pass");
		} else {
			System.out.println("Contact doesn't added and test fail");
		}

//	  Validate organization StartSupportdate
		UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
		String vstartdate = coninfo.getverifyStart_Date();

		if (vstartdate.contains(startdate)) {
			System.out.println("Contact added sucessfully with Stardate and Test pass");
		} else {
			System.out.println("Contact doesn't added with startdate and test fail");
		}

//	  Validate organization Endsupportdate
		UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert
		String venddate = coninfo.getverifyEnd_Date();

		if (venddate.contains(enddate)) {
			System.out.println("Contact added sucessfully with Endate and Test pass");
		} else {
			System.out.println("Contact doesn't  added with enddate and test fail");
		}

		Thread.sleep(4000);

//	  Click on  contact tab
		home.getCont_tab();
		// driver.findElement(By.linkText("Contacts")).click();

//	  Select the contact
		driver.findElement(
				By.xpath("//a[text()='" + cotname + "']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']"))
				.click();

		// driver.findElement(By.linkText(cont)).click();

		// Click on 'Delete' button
		// driver.findElement(By.xpath("//input[@value='Delete']")).click();

		Thread.sleep(3000);

//	  Handle alert popup
		wutil.handelAlerPopupAccept(driver);

		// Write back data to excel file
		exeutil.writeBackDatatoExcelFile("contact", 7, 4, 4, "pass");

		// close excel file
		exeutil.closeExcelFile();

	}

}
