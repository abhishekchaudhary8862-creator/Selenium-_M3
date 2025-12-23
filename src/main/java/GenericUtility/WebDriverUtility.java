package GenericUtility;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	

	// Navigate to application
	public void navigateToApplication(WebDriver driver,String url) {
		driver.get(url);
	}

	// Fetch the Title
	public String fetchTheTitle(WebDriver driver) {

		String title = driver.getTitle();
		return title;
	}

	// Fetch Current url
	public String fetchCurrentUrl(WebDriver driver) {
		String currenturl = driver.getCurrentUrl();
		return currenturl;
	}

	// Fetch PageSource
	public String fetchPageSource(WebDriver driver) {

		String sourceCode = driver.getPageSource();
		return sourceCode;
	}

	// Manage--->Window--->Maximize the window
	public void maximizeTheWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}

	// Manage--->Window--->minimize the window
	public void minimizeThewindow(WebDriver driver) {
		driver.manage().window().minimize();

	}

	// Manage---->Window--->FullScreen
	public void getFullScreen(WebDriver driver) {
		driver.manage().window().fullscreen();
	}

	// Manage--->Window--->GetSize of the window
	public Dimension fetchTheSize(WebDriver driver) {
		Dimension size = driver.manage().window().getSize();
		return size;

	}

	// Manage--->Window--->GetPosition of the window
	public Point fetchThePosition(WebDriver driver) {
		Point position = driver.manage().window().getPosition();
		return position;
	}

	// Manage--->Window--->setSize of the window
	public void setSizeOfwindow(WebDriver driver,int h, int w) {
		driver.manage().window().setSize(new Dimension(h, w));
	}

	// Manage--->Window--->setPosition of the window
	public void setPositionOfWindow(WebDriver driver,int x, int y) {
		driver.manage().window().setPosition(new Point(x, y));
	}

	// Navigate method ---->Refresh the window
	public void refreshTheWebPage(WebDriver driver) {
		driver.navigate().refresh();
	}

	// Navigate method--->Previous webpage
	public void navigateToPreviouspage(WebDriver driver) {
		driver.navigate().back();
	}

	// Navigate method----->forward webpage
	public void navigateToNextpage(WebDriver driver) {
		driver.navigate().forward();
	}

	// Navigate method--->Navigate to String url
	public void navigateToWebpage(WebDriver driver,String url) {
		driver.navigate().to(url);
	}
	
	// Navigate method--->Navigate to ur_url
	public void navigateToWP_usingUrl(WebDriver driver,String url) throws MalformedURLException {
		driver.navigate().to(new URL(url));
	}

	// Get Window handle
	public String fetchParentWindowId(WebDriver driver) {
		String parentId = driver.getWindowHandle();
		return parentId;

	}

	// Get Multiple Window handles
	public Set<String> fetchMultiplehWindowIds(WebDriver driver) {
		Set<String> wids = driver.getWindowHandles();
		return wids;
	}

	
	public void swithTowindowUsingTile(WebDriver driver,String title) {
		Set<String>	wids=driver.getWindowHandles();
		for (String s : wids) {
			driver.switchTo().window(s);
			if(driver.getTitle().contains(title)) {
				break;
			}
		}
	}
	
	public void swithTowindowUsingUrl(WebDriver driver,String url) {
		Set<String>	wids=driver.getWindowHandles();
		for (String s : wids) {
			driver.switchTo().window(s);
			if(driver.getCurrentUrl().contains(url)) {
				driver.manage().window().maximize();
				break;
			}
		}
	}
	
	//
	public void switchBackToParent(WebDriver driver,String pwid) {
		driver.switchTo().window(pwid);
	}
	
	public void switchToFrame_Index(WebDriver driver,int index) {
		driver.switchTo().frame(index);
	}
	
	public void switchToFrame_IdName(WebDriver driver,String id_name) {
		driver.switchTo().frame(id_name);
	}
	
	public void swithToFrame_element(WebDriver driver,WebElement ele) {
		driver.switchTo().frame(ele);
	}
	
	public void swithFromFrameToMWP(WebDriver driver) {
		driver.switchTo().defaultContent();
	}
	
	public void swithtoParentFrame(WebDriver driver) {
		driver.switchTo().parentFrame();
	}

	
	// Handel alert popup--->submit
	public void handelAlerPopupAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}

	// Handel alert popup--->cancel
	public void handelAlerPopupCancel(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}

	
	public String handelAlerPopupGetText(WebDriver driver) {
		String text=driver.switchTo().alert().getText();
		return text;
		
	}
	
	public void handelAlerPopupSendtext(WebDriver driver,String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	
	//implicit wait
	public void waitForAnElement(WebDriver driver,String time) {
		
		long timeouts=Long.parseLong(time);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeouts));
	}
	
	//Explicity wait
	public void waitUntilEle_Displayed(WebDriver driver,String time,WebElement ele) {
		long timeouts=Long.parseLong(time);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	
	public void waitUntilEle_Clickable(WebDriver driver,String time,WebElement ele) {
		long timeouts=Long.parseLong(time);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
	}
	
	public void waitUntilTitle_Displayed(WebDriver driver,String time,String title) {
		long timeouts=Long.parseLong(time);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		wait.until(ExpectedConditions.titleContains(title));
	}
	
	//Select Class Methods
	public void selectByIndex(WebElement ddele,int index) {
		Select s=new Select(ddele);
		s.selectByIndex(index);
	}
	
	public void selectByValue(WebElement ddele,String value) {
		Select s=new Select(ddele);
		s.selectByValue(value);
	}
	public void selectByVisibleText(WebElement ddele,String text) {
		Select s=new Select(ddele);
		s.selectByVisibleText(text);
	}
	
	public void deSelectByIndex(WebElement ddele,int index) {
		Select s=new Select(ddele);
		s.deselectByIndex(index);
	}
	
	public void deSelectbyvalue(WebElement ddele,String value) {
		Select s=new Select(ddele);
		s.deselectByValue(value);
	}
	public void deSelectByVisibleText(WebElement ddele,String text) {
		Select s=new Select(ddele);
		s.deselectByVisibleText(text);
	}
	
	public void deSelectAllOption(WebElement ddele) {
		Select s=new Select(ddele);
		s.deselectAll();
	}
	
	public void firstSelectedOption(WebElement ddele) {
		Select s=new Select(ddele);
		s.getFirstSelectedOption();
	}
	
	public List<WebElement> fetchAllSelectOption(WebElement ddele) {
		Select s=new Select(ddele);
	  List<WebElement> allSelectedOption = s.getAllSelectedOptions();
	  return allSelectedOption;
	}
	
	public List<WebElement> fetchAllOption(WebElement ddele) {
		Select s=new Select(ddele);
	  List<WebElement> allOption = s.getAllSelectedOptions();
	  return allOption;
	}
	
	public boolean multiple(WebElement ddele) {
		Select s=new Select(ddele);
	 boolean multiselect = s.isMultiple();
	  return multiselect;
	}
	
	
	//Actions class Methods
	public void drageandDropElement(WebDriver driver,WebElement source, WebElement target) {
		Actions act = new Actions(driver);
		act.dragAndDrop(source, target).perform();

	}
	
	public void usingMousehover(WebDriver driver,WebElement hover) {
		Actions act = new Actions(driver);
		act.moveToElement(hover).perform();

	}
	
	public void UsingRightClickOnElement(WebDriver driver,WebElement ele) {
		Actions act = new Actions(driver);
		act.contextClick(ele).perform();;

	}
	
	public void scrollWebpageUsingAxis(WebDriver driver,int x, int y){
		Actions act =new Actions(driver);
		act.scrollByAmount(x, y).perform();
		
	}
	
	public void scrollWebpageUsingEle(WebDriver driver,WebElement ele){
		Actions act =new Actions(driver);
		act.scrollToElement(ele).perform();
		
	}
	
	public void releaseAnElement(WebDriver driver,WebElement ele) {
		Actions act=new Actions(driver);
		act.release(ele).perform();
		
	}
	
	public void usingClickAndHoldElement(WebDriver driver,WebElement ele) {
		Actions act = new Actions(driver);
		act.clickAndHold(ele).perform();

	}
	
	public void dragAndDropElement(WebDriver driver,WebElement dragele, WebElement dropele) {
		Actions act = new Actions(driver);
		act.dragAndDrop(dragele,dropele).perform();;

	}
	
	public void doubleclickOnElement(WebDriver driver,WebElement ele) {
		Actions act = new Actions(driver);
		act.doubleClick(ele).perform();

	}
	

	// Close the Browser
	public void closeTheBrowser(WebDriver driver) {
		driver.close();
	}

	// Quite the Browser
	public void qutiTheBrowser(WebDriver driver) {
		driver.quit();
	}

}
