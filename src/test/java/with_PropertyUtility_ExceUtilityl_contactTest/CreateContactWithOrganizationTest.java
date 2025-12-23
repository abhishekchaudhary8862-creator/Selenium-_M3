package with_PropertyUtility_ExceUtilityl_contactTest;

import java.io.IOException;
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

public class CreateContactWithOrganizationTest extends BaseClass {

	@Test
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

		LoginPompage l = new LoginPompage(driver);
		HomePomPage home = new HomePomPage(driver);

//		Click on the organization tab
		UtilityObjectClass.getStest().log(Status.INFO,"");
		home.getOrg_tab();
		// driver.findElement(By.linkText("Organizations")).click();

//		Click on the Organization + icon
		UtilityObjectClass.getStest().log(Status.INFO,"");
		OrgPomPage org = new OrgPomPage(driver);
		org.getPluseicon();
		// driver.findElement(By.xpath("//img[@title='Create
		// Organization...']")).click();

//		"In Organization Information tab Enter Organization Name and click on save button
		UtilityObjectClass.getStest().log(Status.INFO,"");
		CreateOrgPomPage crtorg = new CreateOrgPomPage(driver);
		crtorg.getOrgname(orgname);
		// driver.findElement(By.name("accountname")).sendKeys(orgname);

//		click on save button
		UtilityObjectClass.getStest().log(Status.INFO,"");
		crtorg.getsavebutton();
		// driver.findElement(By.xpath("//input[@value=\" Save \"]")).click();

//		Validate orgnames is added sucessfully
		UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert
		OrgInfoPomPage orginfo = new OrgInfoPomPage(driver);
		String oname = orginfo.getVerify_orginfo();
		// driver.findElement(By.xpath("//span[contains(text(),'Organization
		// Information')]"));

		if (oname.contains(orgname)) {
			System.out.println("Organization added sucessfully and Test pass");
		} else {
			System.out.println("Organization doesn't added and test fail");
		}

		// refresh the webpage
		wutil.refreshTheWebPage(driver);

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

//		Enter Name in LastName field
		CreateContactPomPage crtcon = new CreateContactPomPage(driver);
		crtcon.getLastname(lastname);
		// driver.findElement(By.name("lastname")).sendKeys(lastname);

//		In organization filed click on the + icon
		UtilityObjectClass.getStest().log(Status.INFO,"");
		crtcon.getOrgnamepluseicon();

		// driver.findElement(By.xpath("(//img[@src='themes/softed/images/select.gif'])[1]")).click();

//		Switch the driver control to new window
//		In the search bar enter the organization name and click on the search button
		String PrtwindowId = wutil.fetchParentWindowId(driver);

		wutil.swithTowindowUsingUrl(driver,"Accounts&action");
		
		crtcon.getSearchtf(orgname);
		// driver.findElement(By.id("search_txt")).sendKeys(orgname);
		UtilityObjectClass.getStest().log(Status.INFO,"");
		 crtcon.getSearchbtn();
		// driver.findElement(By.name("search")).click();
		driver.findElement(By.linkText(orgname)).click();

//		Switch  the driver control to main page"
		driver.switchTo().window(PrtwindowId);

		// In the contact infromation tab click on the save button
		UtilityObjectClass.getStest().log(Status.INFO,"");
		crtcon.getSavebutton();
		// driver.findElement(By.xpath("//input[@value=' Save ']")).click();

		// Validate contact name is added successfully
		UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert
		ContactInfoPomPage coninfo = new ContactInfoPomPage(driver);

		String cotname = coninfo.getVerifyLastname();

		if (cotname.contains(lastname)) {
			System.out.println("Contact added sucessfully and Test pass");
		} else {
			System.out.println("Contact doesn't added and test fail");
		}
//		Click on the contact tab
		home.getCont_tab();

		// driver.findElement(By.linkText("Contacts")).click();

//		Select the Contact & Click on Del button
		driver.findElement(By.xpath(
						"//a[text()='" + lastname + "']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']"))
				.click();

		Thread.sleep(2000);

//		Handel alert popup
		wutil.handelAlerPopupAccept(driver);

		
		// Write back data to excel file
		exeutil.writeBackDatatoExcelFile("contact", 4, 4, 4, "pass");

		// close the excel file
		exeutil.closeExcelFile();

	}

}
