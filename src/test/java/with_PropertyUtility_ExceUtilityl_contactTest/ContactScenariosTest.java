package with_PropertyUtility_ExceUtilityl_contactTest;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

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
import POMUtility.CreateOrgPomPage;
import POMUtility.HomePomPage;
import POMUtility.LoginPompage;
import POMUtility.OrgInfoPomPage;
import POMUtility.OrgPomPage;

@Listeners(GenericUtility.ListernerUtility.class)
public class ContactScenariosTest extends BaseClass {

	@Test(retryAnalyzer = GenericUtility.RetryAnalyserUtility.class)
		public void creatConTest() throws InterruptedException, IOException {

			// Instances
		     UtilityObjectClass.getStest().log(Status.INFO,"Instance is created");
			JavaUtility jutil = new JavaUtility();
			ExcelFileUtility exeutil = new ExcelFileUtility();
			WebDriverUtility wutil = new WebDriverUtility();

			// Fetch Common Data form Property file Utility Create object for it

			// Create RandomUtility object
			UtilityObjectClass.getStest().log(Status.INFO,"RandomUtility object is created");
			int randomint = jutil.getRandomNumber();

			// Fetch TestData from excel by using Excel Utility----Crate an object for Excel
			// Utility
			String conname = exeutil.fetchDataFromExcelFile("contact", 1, 2) + randomint;

//			Open to the browser

			LoginPompage l = new LoginPompage(driver);
			HomePomPage home = new HomePomPage(driver);
			UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");

			SoftAssert sf = new SoftAssert();
			sf.assertEquals(home.getHome_Header(), "Home");

//			login--User name & password click on register button
//	 		Identify the User name text field and pass the text
			// driver.findElement(By.name("user_name")).sendKeys(username);

//			 Identify the password text field and pass the text
			// driver.findElement(By.name("user_password")).sendKeys(password);

//			 Identify the login button
//			driver.findElement(By.id("submitButton")).click();

//		Click on the contact tab
			UtilityObjectClass.getStest().log(Status.INFO,"");
			home.getCont_tab();
			// driver.findElement(By.linkText("Contacts")).click();

//		Click on the Contact + icon
			UtilityObjectClass.getStest().log(Status.INFO,"");
			ContactPomPage con = new ContactPomPage(driver);
			con.getPluseicon();
			// driver.findElement(By.xpath("//img[@title='Create
			// Contact...']")).click();

//		"Fill Name in lastName field and
			UtilityObjectClass.getStest().log(Status.INFO,"");
			CreateContactPomPage crtcon = new CreateContactPomPage(driver);
			crtcon.getLastname(conname);

			// driver.findElement(By.name("lastname")).sendKeys(conname);

//		 click on the save button"
			UtilityObjectClass.getStest().log(Status.INFO,"");
			crtcon.getSavebutton();

			// driver.findElement(By.xpath("//input[@type='submit']")).click();

//		Validate contact name added Successfully
			ContactInfoPomPage continfo = new ContactInfoPomPage(driver);
			String verifyconname = continfo.getVerifyLastname();

			// Using Assertion Validate contact name

			Assert.assertEquals(verifyconname, conname, "Validate contname is failed");

//		Click on  contact tab
			UtilityObjectClass.getStest().log(Status.INFO,"");
			home.getCont_tab();
			// driver.findElement(By.linkText("Contacts")).click();

//		Select the contact & Click on 'Del' button

			// List<WebElement> eleme =
			// driver.findElements(By.xpath("//a[text()='"+conname+"']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']"));
			// System.out.println(eleme);

			driver.findElement(By
					.xpath("//a[text()='" + conname + "']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']"))
					.click();
			Thread.sleep(3000);

			// Thread.sleep(3000);

//		Handle alert popup
			wutil.handelAlerPopupAccept(driver);

			// driver.switchTo().alert().accept();

			// Call logout method

//		Mouse hover on admin icon 
			// WebElement admin =
			// driver.findElement(By.xpath("//img[contains(@src,'user')]"));

			// wutil.usingMousehover(admin);

//			Actions act = new Actions(driver);
//			act.moveToElement(admin).perform();

//		Click on Administrator and Click on sigout link 
			// driver.findElement(By.linkText("Sign Out")).click();

			// close the broswer
			// driver.quit();

			// Write back data to excel file
			exeutil.writeBackDatatoExcelFile("contact", 1, 3, 3, "pass");

			// close excel file
			exeutil.closeExcelFile();
			sf.assertAll();

		

	}


	@Test(retryAnalyzer = GenericUtility.RetryAnalyserUtility.class)
		public void createContactwithorgTest() throws InterruptedException, IOException {

			// Instance
		UtilityObjectClass.getStest().log(Status.INFO,"Instance is created");
			JavaUtility jutil = new JavaUtility();
			ExcelFileUtility exeutil = new ExcelFileUtility();
			WebDriverUtility wutil = new WebDriverUtility();

			// Create RandomUtility object
			UtilityObjectClass.getStest().log(Status.INFO,"RandomUtility object is created");
			int randomint = jutil.getRandomNumber();

			// Fetch Test Data from the Excel File
			String orgname = exeutil.fetchDataFromExcelFile("contact", 4, 2) + randomint;
			String lastname = exeutil.fetchDataFromExcelFile("contact", 4, 3);

			System.out.println(orgname);
			System.out.println(lastname);

//			Open to the browser
			LoginPompage l = new LoginPompage(driver);
			HomePomPage home = new HomePomPage(driver);
			UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");

			SoftAssert sf = new SoftAssert();
			sf.assertEquals(home.getHome_Header(), "Home");

//			Identify the Username field and pass the texts
//			driver.findElement(By.name("user_name")).sendKeys(username);
			//
//			// Identify the password field and pass texts
//			driver.findElement(By.name("user_password")).sendKeys(password);
			//
//			// Identify the login button and click on it
//			driver.findElement(By.id("submitButton")).click();

//			Click on the organization tab
			UtilityObjectClass.getStest().log(Status.INFO,"");
			home.getOrg_tab();
			// driver.findElement(By.linkText("Organizations")).click();

//			Click on the Organization + icon
			UtilityObjectClass.getStest().log(Status.INFO,"");
			OrgPomPage org = new OrgPomPage(driver);
			org.getPluseicon();
			// driver.findElement(By.xpath("//img[@title='Create
			// Organization...']")).click();

//			"In Organization Information tab Enter Organization Name and click on save button
			UtilityObjectClass.getStest().log(Status.INFO,"");
			CreateOrgPomPage crtorg = new CreateOrgPomPage(driver);
			crtorg.getOrgname(orgname);
			// driver.findElement(By.name("accountname")).sendKeys(orgname);

//			click on save button
			UtilityObjectClass.getStest().log(Status.INFO,"");
			crtorg.getsavebutton();
			// driver.findElement(By.xpath("//input[@value=\" Save \"]")).click();

//			Validate orgnames is added sucessfully
			OrgInfoPomPage orginfo = new OrgInfoPomPage(driver);
			String oname = orginfo.getVerify_orginfo();
			UtilityObjectClass.getStest().log(Status.INFO,"");
			// driver.findElement(By.xpath("//span[contains(text(),'Organization
			// Information')]"));

			// Using Assertion orgname
			UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
			Assert.assertTrue(oname.contains(orgname), "Validate orgname is Failed");

			// refresh the webpage

//			Click on the contact tab
			UtilityObjectClass.getStest().log(Status.INFO,"");
			home.getCont_tab();
			// driver.findElement(By.linkText("Contacts")).click();

//			Click on the Contact + icon
			ContactPomPage con = new ContactPomPage(driver);
			con.getPluseicon();

			// driver.findElement(By.xpath("//img[@title='Create
			// Contact...']")).click();

//			Enter Name in LastName field
			CreateContactPomPage crtcon = new CreateContactPomPage(driver);
			crtcon.getLastname(lastname);
			// driver.findElement(By.name("lastname")).sendKeys(lastname);

//			In organization filed click on the + icon
			UtilityObjectClass.getStest().log(Status.INFO,"");
			crtcon.getOrgnamepluseicon();

			// driver.findElement(By.xpath("(//img[@src='themes/softed/images/select.gif'])[1]")).click();

//			Switch the driver control to new window
//			In the search bar enter the organization name and click on the search button
			String PrtwindowId = wutil.fetchParentWindowId(driver);

			wutil.swithTowindowUsingUrl(driver, "Accounts&action");

			crtcon.getSearchtf(orgname);
			// driver.findElement(By.id("search_txt")).sendKeys(orgname);

			crtcon.getSearchbtn();
			// driver.findElement(By.name("search")).click();
			driver.findElement(By.linkText(orgname)).click();

//			Switch  the driver control to main page"
			driver.switchTo().window(PrtwindowId);

			// In the contact infromation tab click on the save button
			crtcon.getSavebutton();
			// driver.findElement(By.xpath("//input[@value=' Save ']")).click();

			// Validate contact name is added successfully
			ContactInfoPomPage coninfo = new ContactInfoPomPage(driver);

			String cotname = coninfo.getVerifyLastname();

			// using Assertion
			UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
			Assert.assertEquals(cotname.contains(lastname), true);

//			Click on the contact tab
			UtilityObjectClass.getStest().log(Status.INFO,"");
			home.getCont_tab();

			// driver.findElement(By.linkText("Contacts")).click();

//			Select the Contact & Click on Del button
			driver.findElement(By
					.xpath("//a[text()='" + lastname + "']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']"))
					.click();

			Thread.sleep(2000);

//			Handel alert popup
			wutil.handelAlerPopupAccept(driver);

			// driver.switchTo().alert().accept();

			// call logout method

//			Mouse hover on admin icon
			// WebElement reg =
			// driver.findElement(By.xpath("//img[contains(@src,'user')]"));

			// wutil.usingMousehover(reg);
//			Actions act=new Actions(driver);
//			act.moveToElement(reg).perform();

//			 Click on sigout link
			// driver.findElement(By.linkText("Sign Out")).click();

			// close the browser

			// Write back data to excel file
			exeutil.writeBackDatatoExcelFile("contact", 4, 4, 4, "pass");

			// close the excel file
			exeutil.closeExcelFile();

			sf.assertAll();

		}

	
	@Test(retryAnalyzer = GenericUtility.RetryAnalyserUtility.class)
		public void createConwithSupportDateTest() throws InterruptedException, IOException {

			// Instance
		UtilityObjectClass.getStest().log(Status.INFO,"Instance is created");
			JavaUtility jutil = new JavaUtility();
			ExcelFileUtility exeutil = new ExcelFileUtility();
			WebDriverUtility wutil = new WebDriverUtility();

			// Create RandomUtility object
			UtilityObjectClass.getStest().log(Status.INFO,"RandomUtility object is created");
			int randomint = jutil.getRandomNumber();

			// Create object of ExcelUtility to fetch data from excel
			String cont = exeutil.fetchDataFromExcelFile("contact", 7, 2) + randomint;
			// String cont = "test01";

//			Open to the browser
			LoginPompage l = new LoginPompage(driver);
			HomePomPage home = new HomePomPage(driver);

//			login--User name & password click on register button
//			// Identify the User name text field and pass the text
//			driver.findElement(By.name("user_name")).sendKeys(username);
			//
//			// Identify the password text field and pass the text
//			driver.findElement(By.name("user_password")).sendKeys(password);
			//
//			// Idntify the login button
//			driver.findElement(By.id("submitButton")).click();

//			Click on the contact tab
			UtilityObjectClass.getStest().log(Status.INFO,"Identify contact tab and Click on it");
			home.getCont_tab();
			// driver.findElement(By.linkText("Contacts")).click();

//			Click on the Contact + icon
			UtilityObjectClass.getStest().log(Status.INFO,"");
			ContactPomPage con = new ContactPomPage(driver);
			con.getPluseicon();

			// driver.findElement(By.xpath("//img[@title='Create
			// Contact...']")).click();

//			"Fill Name in lastName field and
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

//		   click on the save button"
			UtilityObjectClass.getStest().log(Status.INFO,"");
			crtcon.getSavebutton();
			// driver.findElement(By.xpath("//input[@value=' Save ']")).click();

//		  Validate Contact name added successfully 
			UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
			ContactInfoPomPage coninfo = new ContactInfoPomPage(driver);

			String cotname = coninfo.getVerifyLastname();
			// using Assert Validate cotname
			Assert.assertEquals(cotname, cont, "v");
			if (cotname.contains(cont)) {
				System.out.println("Contact added sucessfully and Test pass");
			} else {
				System.out.println("Contact doesn't added and test fail");
			}

//		  Validate organization StartSupportdate
			UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
			String vstartdate = coninfo.getverifyStart_Date();

			if (vstartdate.contains(startdate)) {
				System.out.println("Contact added sucessfully with Stardate and Test pass");
			} else {
				System.out.println("Contact doesn't added with startdate and test fail");
			}

//		  Validate organization Endsupportdate
			UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
			String venddate = coninfo.getverifyEnd_Date();

			if (venddate.contains(enddate)) {
				System.out.println("Contact added sucessfully with Endate and Test pass");
			} else {
				System.out.println("Contact doesn't  added with enddate and test fail");
			}

			Thread.sleep(4000);

//		  Click on  contact tab
			home.getCont_tab();
			// driver.findElement(By.linkText("Contacts")).click();

//		  Select the contact
			driver
					.findElement(By.xpath(
							"//a[text()='" + cotname + "']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']"))
					.click();

			// driver.findElement(By.linkText(cont)).click();

			// Click on 'Delete' button
			// driver.findElement(By.xpath("//input[@value='Delete']")).click();

			Thread.sleep(3000);

//		  Handle alert popup
			wutil.handelAlerPopupAccept(driver);

			// Call logout method from HomePomPageUtility
			//home.logout(wutil);

			// Mouse hover on admin icon
			// WebElement reg =
			// driver.findElement(By.xpath("//img[contains(@src,'user')]"));
			// wutil.usingMousehover(reg);

//		  Click on Administrator and Click on sigout link
			// driver.findElement(By.linkText("Sign Out")).click();

			// Close the browser

			// Write back data to excel file
			exeutil.writeBackDatatoExcelFile("contact", 7, 4, 4, "pass");

			// close excel file
			exeutil.closeExcelFile();

		}

	

}
