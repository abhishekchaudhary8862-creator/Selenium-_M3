package POMUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateContactPomPage {

	// Declare
	@FindBy(xpath = "//span[text()='Creating New Contact']")
	private WebElement createcont_Header;

	@FindBy(name = "lastname")
	private WebElement lastname;

	@FindBy(xpath = "//img[contains(@onclick,'Accounts&action')]")
	private WebElement orgnamepluseicon;

	@FindBy(id="search_txt")
	private WebElement searchtf;
	
	
	@FindBy(name = "search")
	private WebElement searchbtn;

	@FindBy(name = "support_start_date")
	private WebElement start_date;

	@FindBy(name = "support_end_date")
	private WebElement end_date;

	@FindBy(xpath = "//input[@type='submit']")
	private WebElement savebutton;

	// Initialize
	public CreateContactPomPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Utilize

	public String getCreatecont_Header() {
		return createcont_Header.getText();
	}

	public void getLastname(String name) {
		 lastname.sendKeys(name);
	}

	public void getOrgnamepluseicon() {
		 orgnamepluseicon.click();;
	}

	public void getSearchtf(String orgnname) {
		 searchtf.sendKeys(orgnname);;
	}

	public void getSearchbtn() {
		 searchbtn.click();;
	}

	public void getStart_date(String startdate) {
		 start_date.clear();
		 start_date.sendKeys(startdate);
	}

	public void getEnd_date(String enddate) {
		 end_date.clear();
		 end_date.sendKeys(enddate);
	}

	public void getSavebutton() {
		 savebutton.click();
	}

	
}
