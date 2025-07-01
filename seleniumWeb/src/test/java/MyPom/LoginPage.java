package MyPom;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BaseClass {

	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
	
	
	
	//a[text()='Practice']
	
	@FindBy(id="username")
	WebElement usernameBtn;
	
	@FindBy(id="password")
	WebElement passwordBtn;
	
	@FindBy(id="submit")
	WebElement submitButton;
	
	@FindBy(xpath = "//h1[contains(text(),'Logged In')]")
	WebElement successMsg;
	
	@FindBy(xpath="//a[text()='Home']")
	WebElement HomeLink;
	
	
	@FindBy(xpath="//strong[text()='Welcome to Practice Test Automation!']")
	WebElement Nextmsg;
	
	@FindBy(xpath="//a[text()='Practice']")
	WebElement PracticeLink;
	
	@FindBy(xpath="//div[@class=\"post-header\"]//h1")
	WebElement PracticeMsg;
	
	@FindBy(xpath="//a[text()='Courses']")
	WebElement MyCourse;
	
	@FindBy(xpath="//div[@class=\"post-header\"]//h1")
	WebElement CourseMsg;
	
	@FindBy(tagName="a")
	List<WebElement> hyperLinks;
	
	public void myUser(String user) {
		usernameBtn.sendKeys(user);
	}
	public void myPass(String pass) {
		passwordBtn.sendKeys(pass);
	}
	public void mySubmit() {
		submitButton.click();
	}
	
	public void Links() {
		HomeLink.click();
	}
	public void LinkPractice() {
		PracticeLink.click();
	}
	public void LinkCourse() {
		MyCourse.click();
	}
	
	
	public void switchToNewTab() {
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		if (tabs.size() > 1) {
			driver.switchTo().window(tabs.get(1)); // Switch to the second tab
		}
		
	}

	
	public String getSuccessText() {
		try {
			return successMsg.getText();
		} catch (NoSuchElementException e) {
			return "Success message not found";
		}
	}
	public String getNextText() {
		try {
			return Nextmsg.getText();
		} catch (NoSuchElementException e) {
			return "Success message not found";
		}
	}
	
	 public String getNextMsgPractice() {
		 try {
				return PracticeMsg.getText();
			} catch (NoSuchElementException e) {
				return "Success message not found";
			}
	 }
	 public String getCoursePageMsg() {
		return CourseMsg.getText();	 
	 }
	 
	 public int MyLinks() {
		 
		return hyperLinks.size();
	 }
	 
	 
	public void HomeLine(String user,String pass) {
		myUser(user);
		myPass(pass);
		mySubmit();
		switchToNewTab();
	
	}
	
	
	

}
