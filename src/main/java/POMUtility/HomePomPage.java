package POMUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import GenericUtility.WebDriverUtility;

public class HomePomPage {

	// Declare
	@FindBy(partialLinkText = "Home")
	private WebElement Home_Header;
	@FindBy(linkText = "Organizations")
	private WebElement org_tab;
	@FindBy(linkText = "Contacts")
	private WebElement cont_tab;
	@FindBy(xpath = "//img[contains(@src,'user')]")
	private WebElement admin;
	@FindBy(linkText = "Sign Out")
	private WebElement sigout;

	// Initialize
	public HomePomPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
	// Utilize
	public String getHome_Header() {
		return Home_Header.getText();
	}

	public void getOrg_tab() {
		 org_tab.click();;
	}

	public void getCont_tab() {
		 cont_tab.click();;
	}

	public WebElement getAdmin() {
		return admin;
	}

	public void getSigout() {
		 sigout.click();
	}
	
	//Business logic
	public void logout(WebDriverUtility wutil) {
		//wutil.usingMousehover(admin);
		sigout.click();
	}

}
