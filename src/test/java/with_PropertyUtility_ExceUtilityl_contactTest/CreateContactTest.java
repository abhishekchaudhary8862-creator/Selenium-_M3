package with_PropertyUtility_ExceUtilityl_contactTest;

import java.io.IOException;
import java.text.ParseException;
import java.time.Duration;
import java.util.List;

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

public class CreateContactTest extends BaseClass {

	@Test
	public void creatConTest() throws InterruptedException, IOException {

		// Instances
		UtilityObjectClass.getStest().log(Status.INFO,"Instance is created");
		JavaUtility jutil = new JavaUtility();
		ExcelFileUtility exeutil = new ExcelFileUtility();
		WebDriverUtility wutil = new WebDriverUtility();

		// Create RandomUtility object
		UtilityObjectClass.getStest().log(Status.INFO,"RandomUtility object is created");
		int randomint = jutil.getRandomNumber();

		// Fetch TestData from excel by using Excel Utility----Crate an object for Excel
		// Utility
		String conname = exeutil.fetchDataFromExcelFile("contact", 1, 2) + randomint;

		LoginPompage l = new LoginPompage(driver);
		HomePomPage home = new HomePomPage(driver);

//	Click on the contact tab
		UtilityObjectClass.getStest().log(Status.INFO,"Identify contact tab and Click on it ");
		home.getCont_tab();
		// driver.findElement(By.linkText("Contacts")).click();

//	Click on the Contact + icon
		UtilityObjectClass.getStest().log(Status.INFO,"");
		ContactPomPage con = new ContactPomPage(driver);
		con.getPluseicon();
		// driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();

//	"Fill Name in lastName field and
		UtilityObjectClass.getStest().log(Status.INFO,"");
		CreateContactPomPage crtcon = new CreateContactPomPage(driver);
		crtcon.getLastname(conname);

		// driver.findElement(By.name("lastname")).sendKeys(conname);

//	 click on the save button"
		UtilityObjectClass.getStest().log(Status.INFO,"");
		crtcon.getSavebutton();

		// driver.findElement(By.xpath("//input[@type='submit']")).click();

//	Validate contact name added Successfully
		UtilityObjectClass.getStest().log(Status.INFO,"validate using soft assert");
		ContactInfoPomPage continfo = new ContactInfoPomPage(driver);
		String verifyconname = continfo.getVerifyLastname();

		if (verifyconname.contains(conname)) {
			System.out.println("Create Contact Test pass");
		} else {
			System.out.println("Create Contact Test fail");
		}

//	Click on  contact tab
		UtilityObjectClass.getStest().log(Status.INFO,"");
		home.getCont_tab();
		// driver.findElement(By.linkText("Contacts")).click();

//	Select the contact & Click on 'Del' button

		// List<WebElement> eleme =
		// driver.findElements(By.xpath("//a[text()='"+conname+"']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']"));
		// System.out.println(eleme);

		driver.findElement(
				By.xpath("//a[text()='" + conname + "']/ancestor::tr[@bgcolor='white']/descendant::a[text()='del']"))
				.click();
		Thread.sleep(3000);

		// Thread.sleep(3000);

//	Handle alert popup
		wutil.handelAlerPopupAccept(driver);

		// Write back data to excel file
		exeutil.writeBackDatatoExcelFile("contact", 1, 3, 3, "pass");

		// close excel file
		exeutil.closeExcelFile();

	}

}
