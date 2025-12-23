package POMUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrgPomPage {
	
	//Declare
	@FindBy(linkText = "Organizations")
	private WebElement org_header;
	
	@FindBy(xpath = "//img[@title='Create Organization...']")
	private WebElement pluseicon;

	//Initialize
	public OrgPomPage(WebDriver driver) {
     PageFactory.initElements(driver, this);
	}

	//Utilize
	public String getOrg_header() {
		return org_header.getText();
	}

	public void getPluseicon() {
		 pluseicon.click();
	}
	
	
	

}
