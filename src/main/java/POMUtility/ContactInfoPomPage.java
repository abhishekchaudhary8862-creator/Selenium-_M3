package POMUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactInfoPomPage {

	// Declare
	@FindBy(xpath = "//span[contains(text(),'Contact Information')]")
	private WebElement verfiy_contactInfoHeader;

	@FindBy(id="dtlview_Last Name")
	private WebElement verify_conlastname;

	@FindBy(xpath = "//td[@id='mouseArea_Organization Name']/a")
	private WebElement verify_orgname;

	@FindBy(id = "dtlview_Support Start Date")
	private WebElement verify_start_Date;

	@FindBy(id = "dtlview_Support End Date")
	private WebElement verify_end_Date;

	// Initialize

	public ContactInfoPomPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// utilize
	public String getVerifyContactInfo_Header() {
		return verfiy_contactInfoHeader.getText();
	}

	public String getVerifyLastname() {
		return verify_conlastname.getText();
	}

	public String getVerifyOrgname() {
		return verify_orgname.getText();
	}

	public String getverifyStart_Date() {
		return verify_start_Date.getText();
	}

	public String getverifyEnd_Date() {
		return verify_end_Date.getText();
	}

}
