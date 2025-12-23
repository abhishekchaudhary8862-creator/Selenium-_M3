package POMUtility;

import java.security.PrivateKey;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPomPage {

	// Declare
	@FindBy(linkText = "Contacts")
	private WebElement contact_header;

	@FindBy(xpath = "//img[@title='Create Contact...']")
	private WebElement pluseicon;

	// Initialize

	public ContactPomPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Utilize

	public String getContact_header() {
		return contact_header.getText();
	}

	public void getPluseicon() {
		pluseicon.click();
	}

}
