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
import org.openqa.selenium.support.ui.Select;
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

public class CreateOrganizationWithIndustryAndTypeTest extends BaseClass {

	@Test
	public void createorgwithIndustryAndTypeTest() throws InterruptedException, IOException {

		
		//Instance 
		UtilityObjectClass.getStest().log(Status.INFO,"Instance is created");
		JavaUtility jutil = new JavaUtility();
		ExcelFileUtility exeutil = new ExcelFileUtility();
		WebDriverUtility wutil = new WebDriverUtility();
		
		// Create RandomUtility object
		UtilityObjectClass.getStest().log(Status.INFO,"RandomUtility object is created");
		int randomint = jutil.getRandomNumber();

		// Create object of ExcelUtility to fetch data from excel
		String orgname = exeutil.fetchDataFromExcelFile("organization", 4, 2) + randomint;
		String industry = exeutil.fetchDataFromExcelFile("organization", 4, 3);
		String type = exeutil.fetchDataFromExcelFile("organization", 4, 4);

		// launch the browser
		LoginPompage l=new LoginPompage(driver);
        HomePomPage home=new HomePomPage(driver);

//		Click on the organization tab
        UtilityObjectClass.getStest().log(Status.INFO,"Identify organization tab and Click on it ");
		home.getOrg_tab();
		//driver.findElement(By.linkText("Organizations")).click();

//		Click on the Organization + icon
		UtilityObjectClass.getStest().log(Status.INFO,"");
		OrgPomPage org=new OrgPomPage(driver);
		org.getPluseicon();
		//driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

//		"In Organization Information tab Enter Organization Name and click on save button
		UtilityObjectClass.getStest().log(Status.INFO,"");
		CreateOrgPomPage crtorg=new CreateOrgPomPage(driver);
		crtorg.getOrgname(orgname);
		//driver.findElement(By.name("accountname")).sendKeys(orgname);

		// Identify the Industry dropdown field and select the value by using select
		// class value method
		UtilityObjectClass.getStest().log(Status.INFO,"");
		
		WebElement industryDD = crtorg.getIndustryDD(industry);
		wutil.selectByValue(industryDD, industry);

		// Identify the Type drop down field select the value by using select class
		// Index method
		UtilityObjectClass.getStest().log(Status.INFO,"");
		WebElement typeDD = crtorg.getTypeDD(type);
		wutil.selectByValue(typeDD, type);

//		click on save button
		UtilityObjectClass.getStest().log(Status.INFO,"");
		crtorg.getsavebutton();
		//driver.findElement(By.xpath("//input[@value=\"  Save  \"]")).click();

//		Validate organization info name
		UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
		OrgInfoPomPage orginfo=new OrgInfoPomPage(driver);
		String vname = orginfo.getVerify_orginfo();
				//driver.findElement(By.xpath("//span[contains(text(),'Organization Information')]"));

		if (vname.contains(orgname)) {
			System.out.println("org added sucessfully test pass");
		} else {
			System.out.println("org not added sucessfully test failed");
		}

		// Validate Industry
		UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
		String vIndustry = orginfo.getVerify_industrydd();
				//driver.findElement(By.id("dtlview_Industry"));

		if (vIndustry.contains(industry)) {
			System.out.println("org added sucessfully with Industry test pass");
		} else {
			System.out.println("org not added sucessfully with Industry test failed");
		}

		// Validate Type
		UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
		String vtype = orginfo.getVerify_typedd();
				//driver.findElement(By.id("dtlview_Type"));

		if (vtype.contains(type)) {
			System.out.println("org added sucessfully with type test pass");
		} else {
			System.out.println("org not added sucessfully with type test failed");
		}

//		Click on  organization tab
		UtilityObjectClass.getStest().log(Status.INFO,"");
		home.getOrg_tab();

//		Select the Organization & Click on 'Del' button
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

	}
}
