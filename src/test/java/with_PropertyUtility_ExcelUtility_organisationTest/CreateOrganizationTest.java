package with_PropertyUtility_ExcelUtility_organisationTest;

import java.io.IOException;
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

public class CreateOrganizationTest extends BaseClass {

	@Test
	public void createorgTest() throws InterruptedException, IOException {

		// Instance
		UtilityObjectClass.getStest().log(Status.INFO,"Instance is created");
		// file------PropertyFileUtility
		JavaUtility jutil = new JavaUtility(); // -------Method of java-------------JavaUtility
		ExcelFileUtility exeutil = new ExcelFileUtility(); // -------Fetching Test Data from Excel
															// file-----ExcelFileUtility
		WebDriverUtility wutil = new WebDriverUtility(); // -------Selenium--- WebDriver Methods-------WebDriverUtility

		// Create RandomUtility object
		UtilityObjectClass.getStest().log(Status.INFO,"RandomUtility object is created");
		int randomint = jutil.getRandomNumber();

		// Fetch Test Data from the Excel File
		String orgname = exeutil.fetchDataFromExcelFile("organization", 1, 2) + randomint;
		System.out.println(orgname);

		LoginPompage l = new LoginPompage(driver);
		HomePomPage home = new HomePomPage(driver);

//			Click on the organization tab using -----HomePomPage Utility
		UtilityObjectClass.getStest().log(Status.INFO,"Identify organization tab and Click on it ");
		home.getOrg_tab();

//			Click on the Organization + icon
		UtilityObjectClass.getStest().log(Status.INFO,"");
		OrgPomPage org = new OrgPomPage(driver);
		org.getPluseicon();

//			"In Organization Information tab Enter Organization Name and click on save button
		UtilityObjectClass.getStest().log(Status.INFO,"");
		CreateOrgPomPage crtorg = new CreateOrgPomPage(driver);
		crtorg.getOrgname(orgname);

//			click on save button
		UtilityObjectClass.getStest().log(Status.INFO,"");
		crtorg.getsavebutton();

//			Validate organization
		UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
		OrgInfoPomPage orginfo = new OrgInfoPomPage(driver);
		String vname = orginfo.getVerify_orginfo();

		if (vname.contains(orgname)) {
			System.out.println("org added sucessfully test pass");
		} else {
			System.out.println("org not added sucessfully test failed");
		}

//			Click on  organization tab
		UtilityObjectClass.getStest().log(Status.INFO,"Identify organization tab and Click on it ");
		home.getOrg_tab();
		// driver.findElement(By.linkText("Organizations")).click();

//			Select the Created organization & Click on 'Del' button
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

	}

}
