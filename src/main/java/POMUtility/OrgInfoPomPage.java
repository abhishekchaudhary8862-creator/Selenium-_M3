package POMUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrgInfoPomPage {
	
	//Declare
	@FindBy(xpath = "//span[contains(text(),'Organization Information')]")
	private WebElement verify_orginfo;
	
	@FindBy(id="mouseArea_Organization Name")
	private WebElement verify_orgname;

	@FindBy(id="dtlview_Phone")
	private WebElement verify_orgphone;

	@FindBy(id="dtlview_Industry")
	private WebElement verify_industrydd;

	@FindBy(id="dtlview_Type")
	private WebElement verify_typedd;

	
	//Initialize
	public OrgInfoPomPage(WebDriver driver) {
PageFactory.initElements(driver, this);	}


	//Utilize
	public String getVerify_orginfo() {
		return verify_orginfo.getText();
	}


	public String getVerify_orgname() {
		return verify_orgname.getText();
	}


	public String getVerify_orgphone() {
		return verify_orgphone.getText();
	}


	public String getVerify_industrydd() {
		return verify_industrydd.getText();
	}


	public String getVerify_typedd() {
		return verify_typedd.getText();
	}
	
	

}
