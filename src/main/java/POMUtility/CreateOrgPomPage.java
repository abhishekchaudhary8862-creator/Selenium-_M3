package POMUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOrgPomPage {

	// Declare
	@FindBy(xpath = "//span[text()='Creating New Organization']")
	private WebElement CNO_Header;

	@FindBy(name = "accountname")
	private WebElement orgname;

	@FindBy(id = "phone")
	private WebElement phno;

	@FindBy(name = "industry")
	private WebElement industryDD;

	@FindBy(name = "accounttype")
	private WebElement typeDD;

	@FindBy(xpath = "//input[@value='  Save  ']")  
	private WebElement savebutton;

	// Initialize
	public CreateOrgPomPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Utilize
	public String getCNO_Header() {
		return CNO_Header.getText();
	}

	public void getOrgname(String ogname) {
		orgname.sendKeys(ogname);
	}

	public void getPhno(String phone) {
		phno.sendKeys(phone);
		;
	}

	public WebElement getIndustryDD(String industry) {
		return industryDD;
	}

	public WebElement getTypeDD(String type) {
		return typeDD;
	}

	public void getsavebutton() {
		savebutton.click();
	}

}
