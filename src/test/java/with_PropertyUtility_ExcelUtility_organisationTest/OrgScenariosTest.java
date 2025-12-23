package with_PropertyUtility_ExcelUtility_organisationTest;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.Reporter;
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
import POMUtility.CreateOrgPomPage;
import POMUtility.HomePomPage;
import POMUtility.LoginPompage;
import POMUtility.OrgInfoPomPage;
import POMUtility.OrgPomPage;

@Listeners(GenericUtility.ListernerUtility.class)
public class OrgScenariosTest extends BaseClass {
	
		@Test(retryAnalyzer = GenericUtility.RetryAnalyserUtility.class)
		public void createorgTest() throws InterruptedException, IOException {

	
			// Instance
				UtilityObjectClass.getStest().log(Status.INFO,"Instance is created" );	// file------PropertyFileUtility
			JavaUtility jutil = new JavaUtility(); // -------Method of java-------------JavaUtility
			ExcelFileUtility exeutil = new ExcelFileUtility(); // -------Fetching Test Data from Excel
																// file-----ExcelFileUtility

			// Create RandomUtility object
			UtilityObjectClass.getStest().log(Status.INFO,"RandomUtility object is created");
			int randomint = jutil.getRandomNumber();

			// Fetch Test Data from the Excel File
			UtilityObjectClass.getStest().log(Status.INFO,"Identify organization tab and Click on it ");
			String orgname = exeutil.fetchDataFromExcelFile("organization", 1, 2) + randomint;
			Reporter.log(orgname,true);


			//LoginPompage l = new LoginPompage(driver); // ------Login page Elements in LoginPOMpage Utility
			HomePomPage home = new HomePomPage(driver); // ------Home page Elements in HomePompage Utility
           
			
			SoftAssert sf=new SoftAssert();
			sf.assertEquals(home.getHome_Header(), "Home");
			UtilityObjectClass.getStest().log(Status.INFO,"");
//				Click on the organization tab using -----HomePomPage Utility
			// driver.findElement(By.linkText("Organizations")).click();
			UtilityObjectClass.getStest().log(Status.INFO,"");
			home.getOrg_tab();

//				Click on the Organization + icon
			UtilityObjectClass.getStest().log(Status.INFO,"");
			OrgPomPage org=new OrgPomPage(driver);
			org.getPluseicon();
			
			//driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

//				"In Organization Information tab Enter Organization Name and click on save button
			UtilityObjectClass.getStest().log(Status.INFO,"");
			CreateOrgPomPage crtorg=new CreateOrgPomPage(driver);
			crtorg.getOrgname(orgname);
			//driver.findElement(By.name("accountname")).sendKeys(orgname);

//				click on save button
			crtorg.getsavebutton();
			
			//driver.findElement(By.xpath("//input[@value=\"  Save  \"]")).click();

//				Validate organization
			OrgInfoPomPage orginfo= new OrgInfoPomPage(driver);
			String vname = orginfo.getVerify_orginfo();

			//using hard assert validate orgname
		  //Assert.assertTrue(vname.contains(orgname));
		  
			Assert.assertTrue(vname.contains(orgname),"validate orgname test failed");

			
//			if (vname.contains(orgname)) {
//				System.out.println("org added sucessfully test pass");
//			} else {
//				System.out.println("org not added sucessfully test failed");
//			}

//				Click on  organization tab
			home.getOrg_tab();
			// driver.findElement(By.linkText("Organizations")).click();

//				Select the Created organization & Click on 'Del' button
			driver.findElement(By.xpath(
					"(//a[text()='" + orgname + "'])[2]/ancestor::tr[@bgcolor=\"white\"]/descendant::a[text()='del']"))
					.click();

			Thread.sleep(3000);

			// Handle alert popup
			wutil.handelAlerPopupAccept(driver);

			// Write back data to excel file
			exeutil.writeBackDatatoExcelFile("organization", 1, 3, 3, "fail");

			// close the excel sheet
			exeutil.closeExcelFile();

			sf.assertAll();
			
			

		}

	
		@Test(retryAnalyzer = GenericUtility.RetryAnalyserUtility.class)
		public void createorgwithIndustryAndTypeTest() throws InterruptedException, IOException {

			// Instance
			UtilityObjectClass.getStest().log(Status.INFO,"Instance is created");
			JavaUtility jutil = new JavaUtility();
			ExcelFileUtility exeutil = new ExcelFileUtility();
			WebDriverUtility wutil = new WebDriverUtility();

			// Fetch Data form Property file Utility Create object for it

			// Create RandomUtility object
			UtilityObjectClass.getStest().log(Status.INFO,"Create RandomUtility object");
			int randomint = jutil.getRandomNumber();

			// Create object of ExcelUtility to fetch data from excel
			String orgname = exeutil.fetchDataFromExcelFile("organization", 4, 2) + randomint;
			String industry = exeutil.fetchDataFromExcelFile("organization", 4, 3);
			String type = exeutil.fetchDataFromExcelFile("organization", 4, 4);

			// launch the browser
			LoginPompage l = new LoginPompage(driver);
			HomePomPage home = new HomePomPage(driver);

			// using assertion validate HeadHomePage
			UtilityObjectClass.getStest().log(Status.PASS,"validate HeadHomePage using SoftAssert ");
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
			UtilityObjectClass.getStest().log(Status.INFO,"Identify organization tab and Click on it ");
			home.getOrg_tab();
			// driver.findElement(By.linkText("Organizations")).click();

//			Click on the Organization + icon
			UtilityObjectClass.getStest().log(Status.INFO,"Identify plusicon and Click on it ");
			OrgPomPage org = new OrgPomPage(driver);
			org.getPluseicon();
			// driver.findElement(By.xpath("//img[@title='Create
			// Organization...']")).click();

//			"In Organization Information tab Enter Organization Name and click on save button
			UtilityObjectClass.getStest().log(Status.INFO,"");
			CreateOrgPomPage crtorg = new CreateOrgPomPage(driver);
			crtorg.getOrgname(orgname);
			// driver.findElement(By.name("accountname")).sendKeys(orgname);

			// Identify the Industry dropdown field and select the value by using select
			// class value method
			UtilityObjectClass.getStest().log(Status.INFO,"Identify ORG TF and Enter org name");
			WebElement industryDD = crtorg.getIndustryDD(industry);
			wutil.selectByValue(industryDD, industry);

			// Identify the Type drop down field select the value by using select class
			// Index method
			UtilityObjectClass.getStest().log(Status.INFO," identify Type DD and select the value");
			WebElement typeDD = crtorg.getTypeDD(type);
			wutil.selectByValue(typeDD, type);

//			click on save button
			UtilityObjectClass.getStest().log(Status.INFO,"Identify save button and Click on it");
			crtorg.getsavebutton();
			// driver.findElement(By.xpath("//input[@value=\" Save \"]")).click();

//			Validate organization info name
			UtilityObjectClass.getStest().log(Status.INFO," validate ORG info name");
			OrgInfoPomPage orginfo = new OrgInfoPomPage(driver);
			String vname = orginfo.getVerify_orginfo();
			// driver.findElement(By.xpath("//span[contains(text(),'Organization
			// Information')]"));

			// using Hard Assert
			UtilityObjectClass.getStest().log(Status.INFO,"validate using hard assert");
			Assert.assertTrue(vname.contains(orgname), "Validate orgn name is failed");

//			if (vname.contains(orgname)) {
//				System.out.println("org added sucessfully test pass");
//			} else {
//				System.out.println("org not added sucessfully test failed");
//			}

			// Validate Industry
			UtilityObjectClass.getStest().log(Status.INFO,"identify Industry DD and select ");
			String vIndustry = orginfo.getVerify_industrydd();
			// driver.findElement(By.id("dtlview_Industry"));

			// using Hard Assert validate industry
			UtilityObjectClass.getStest().log(Status.INFO,"validate using hard assert");
			Assert.assertEquals(vIndustry, industry, "Validate Industry is failed");

//			
//			if (vIndustry.contains(industry)) {
//				System.out.println("org added sucessfully with Industry test pass");
//			} else {
//				System.out.println("org not added sucessfully with Industry test failed");
//			}

			// Validate Type
			UtilityObjectClass.getStest().log(Status.INFO,"identify typed DD and select ");
			
			String vtype = orginfo.getVerify_typedd();
			// driver.findElement(By.id("dtlview_Type"));

			// validate using Assertion
			UtilityObjectClass.getStest().log(Status.INFO,"validate using hard assert");
			Assert.assertEquals(vtype, type, "Validate type is failed");

//			Click on  organization tab
			UtilityObjectClass.getStest().log(Status.INFO,"Identify organization tab and Click on it");
			home.getOrg_tab();
			// driver.findElement(By.linkText("Organizations")).click();

//			Select the Organization & Click on 'Del' button
			driver.findElement(By.xpath(
					"(//a[text()='" + orgname + "'])[2]/ancestor::tr[@bgcolor=\"white\"]/descendant::a[text()='del']"))
					.click();

			Thread.sleep(3000);

			// Handle alert popup
			wutil.handelAlerPopupAccept(driver);

			// Write back data to excel file
			exeutil.writeBackDatatoExcelFile("organization", 4, 5, 5, "pass");

			// close excel sheet
			exeutil.closeExcelFile();

			sf.assertAll();

		}
	
		@Test(retryAnalyzer = GenericUtility.RetryAnalyserUtility.class)
		public void createOrgWithPhoneNumberTest() throws InterruptedException, IOException {

			// Instance
			UtilityObjectClass.getStest().log(Status.INFO,"Instance is created");
			PropertyFileUtility putil = new PropertyFileUtility();
			JavaUtility jutil = new JavaUtility();
			ExcelFileUtility exeutil = new ExcelFileUtility();
			WebDriverUtility wutil = new WebDriverUtility();

			// Fetch Data form Property file Utility Create object for it
			String browser = putil.fetchDataFromPropertyFile("browser");
			String url = putil.fetchDataFromPropertyFile("url");
			String username = putil.fetchDataFromPropertyFile("username");
			String password = putil.fetchDataFromPropertyFile("password");
			String timeouts = putil.fetchDataFromPropertyFile("timeouts");
			;

			// Create RandomUtility object and call Random method
			UtilityObjectClass.getStest().log(Status.INFO,"Create RandomUtility object");
			int randomint = jutil.getRandomNumber();

			// Create object of ExcelUtility to fetch data from excel
			UtilityObjectClass.getStest().log(Status.INFO,"");
			String orgname = exeutil.fetchDataFromExcelFile("organization", 7, 2) + randomint;
			String phonenumber = exeutil.fetchDataFromExcelFile("organization", 7, 3);

			// launch the browser
			LoginPompage l = new LoginPompage(driver);
			HomePomPage home = new HomePomPage(driver);

//			Maximize

//			Implicite wait
			wutil.waitForAnElement(driver, timeouts);

//			Navigate to an application
			wutil.navigateToApplication(driver, url);

			// Using POM Class
			UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
			SoftAssert sf = new SoftAssert();
			sf.assertEquals(home.getHome_Header(), "Home");

//			Click on the organization tab
			UtilityObjectClass.getStest().log(Status.INFO,"Identify organization tab and Click on it ");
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

			// Idenfity the PhoneNumber field and pass the number
			UtilityObjectClass.getStest().log(Status.INFO,"");
			crtorg.getPhno(phonenumber);
			// driver.findElement(By.id("phone")).sendKeys(phonenumber);

			Thread.sleep(3000);

//			click on save button
			UtilityObjectClass.getStest().log(Status.INFO,"");
			crtorg.getsavebutton();
			// driver.findElement(By.xpath("//input[@value=\" Save \"]")).click();

//			Validate organization name
			UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
			OrgInfoPomPage orginfo = new OrgInfoPomPage(driver);
			String vname = orginfo.getVerify_orginfo();
			// driver.findElement(By.xpath("//span[contains(text(),'Organization
			// Information')]"));

//			using Hard Assert validate Orgname
			UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
			Assert.assertTrue(vname.contains(orgname), "validate orgname test failed");

//			Validate phonenumber
			UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
			String vphone = orginfo.getVerify_orgphone();
			// driver.findElement(By.id("mouseArea_Phone"));

			// Using Hard Asset Validate phone Number
			UtilityObjectClass.getStest().log(Status.INFO,"");

			Assert.assertEquals(vphone, phonenumber, "Validate Phone Number test failed");

//			Click on  organization tab
			UtilityObjectClass.getStest().log(Status.INFO,"");
			home.getOrg_tab();
			// driver.findElement(By.linkText("Organizations")).click();

//			Select the Organization & Click on 'Del' button
			driver.findElement(By.xpath(
					"(//a[text()='" + orgname + "'])[2]/ancestor::tr[@bgcolor=\"white\"]/descendant::a[text()='del']"))
					.click();

			Thread.sleep(3000);

			// Handle alert popup
			wutil.handelAlerPopupAccept(driver);

			// logout

//			Mouse hover on admin icon 
			// WebElement admin =
			// driver.findElement(By.xpath("//img[contains(@src,'user')]"));
			// wutil.usingMousehover(admin);

//			Click on sigout link
			// driver.findElement(By.linkText("Sign Out")).click();

			// close the browser

			// Write back data to excel file
			exeutil.writeBackDatatoExcelFile("organization", 7, 4, 4, "pass");

			// close Excel sheet
			exeutil.closeExcelFile();
			sf.assertAll();

		}

	

}
