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

import BaseClassUtility.BaseClass;
import GenericUtility.ExcelFileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.PropertyFileUtility;
import GenericUtility.WebDriverUtility;
import POMUtility.CreateOrgPomPage;
import POMUtility.HomePomPage;
import POMUtility.LoginPompage;
import POMUtility.OrgInfoPomPage;
import POMUtility.OrgPomPage;

public class CreateOrganizationWithPhoneNumberTest extends BaseClass{

	@Test
	public void createOrgWithPhoneNumberTest() throws InterruptedException, IOException {

		//Instance 
		JavaUtility jutil = new JavaUtility();
		ExcelFileUtility exeutil = new ExcelFileUtility();
		WebDriverUtility wutil = new WebDriverUtility();
		
		
		// Create RandomUtility object and call Random method
		int randomint = jutil.getRandomNumber();

		// Create object of ExcelUtility to fetch data from excel
		String orgname = exeutil.fetchDataFromExcelFile("organization", 7, 2) + randomint;
		String phonenumber = exeutil.fetchDataFromExcelFile("organization", 7, 3);

		// launch the browser
		LoginPompage l=new LoginPompage(driver);
        HomePomPage home=new HomePomPage(driver);

//		Click on the organization tab
		home.getOrg_tab();
		//driver.findElement(By.linkText("Organizations")).click();

//		Click on the Organization + icon
		OrgPomPage org=new OrgPomPage(driver);
		org.getPluseicon();
		
		//driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

//		"In Organization Information tab Enter Organization Name and click on save button
		CreateOrgPomPage crtorg=new CreateOrgPomPage(driver);
		crtorg.getOrgname(orgname);
		//driver.findElement(By.name("accountname")).sendKeys(orgname);

		// Idenfity the PhoneNumber field and pass the number
		crtorg.getPhno(phonenumber);
		//driver.findElement(By.id("phone")).sendKeys(phonenumber);

		Thread.sleep(3000);

//		click on save button
		crtorg.getsavebutton();
		//driver.findElement(By.xpath("//input[@value=\"  Save  \"]")).click();

//		Validate organization name
		OrgInfoPomPage orginfo=new OrgInfoPomPage(driver);
		String vname = orginfo.getVerify_orginfo();
				//driver.findElement(By.xpath("//span[contains(text(),'Organization Information')]"));

		if (vname.contains(orgname)) {
			System.out.println("org added sucessfully test pass");
		} else {
			System.out.println("org not added sucessfully test failed");
		}

//		Validate phonenumber
		String vphone = orginfo.getVerify_orgphone();
				//driver.findElement(By.id("mouseArea_Phone"));

		if (vphone.contains(phonenumber)) {
			System.out.println("org added sucessfully with phoneno test pass");
		} else {
			System.out.println("org not added sucessfully with phoneno test failed");
		}
//		Click on  organization tab
		home.getOrg_tab();
		//driver.findElement(By.linkText("Organizations")).click();

//		Select the Organization & Click on 'Del' button
		driver.findElement(By.xpath(
				"(//a[text()='" + orgname + "'])[2]/ancestor::tr[@bgcolor=\"white\"]/descendant::a[text()='del']"))
				.click();

		Thread.sleep(3000);

		// Handle alert popup
		wutil.handelAlerPopupAccept(driver);

		
		// Write back data to excel file
		exeutil.writeBackDatatoExcelFile("organization", 7, 4, 4, "pass");

		// close Excel sheet
		exeutil.closeExcelFile();

	}

}
