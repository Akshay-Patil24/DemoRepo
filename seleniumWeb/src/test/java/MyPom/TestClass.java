package MyPom;
import org.testng.Assert;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestClass {
    WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	@Test(priority=0)
	public void Valid() {
		LoginPage lp = new LoginPage(driver);
		lp.HomeLine("student", "Password123"); // valid login
		
		String actualMessage = lp.getSuccessText(); // Get message
		System.out.println( actualMessage);
		String expected = "Logged In Successfully"; 
		// 🔁 replace with actual text from your success page
		Assert.assertEquals(actualMessage, expected, "✅ Valid Login Test");
	}
	
	@Test (priority=1)
 	public void InValid() {
		LoginPage login=new LoginPage(driver);
		login.HomeLine("incorrectUser", "Password123");
	}
	@Test (priority=2)
	public void InValidPass() {
		LoginPage login=new LoginPage(driver);
		login.HomeLine("student", "incorrectPassword");
	}
	@Test (priority=3)
	public void HomePage() {
		LoginPage login=new LoginPage(driver);
		login.HomeLine("student", "incorrectPassword");
		
		login.Links(); // Click "Home" link
		login.switchToNewTab(); // Switch to new tab
		try {
		    Thread.sleep(2000); // Wait here before checking for Nextmsg
		} catch (InterruptedException e) {
		    e.printStackTrace();
		}
		String actualMessage = login.getNextText(); // Now safe to fetch text
		System.out.println("Links Present on HomePage"+login.MyLinks());
       System.out.println(actualMessage);
	}
	
	@Test (priority=4)
	public void PracticePage() {
		LoginPage login=new LoginPage(driver);
		login.HomeLine("student", "incorrectPassword");
		login.LinkPractice();
		login.switchToNewTab();
		try {
			Thread.sleep(2000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		String actMsg=login.getNextMsgPractice();
		System.out.println("Links Present on PracticePage"+login.MyLinks());
		System.out.println(actMsg);
		
	}
	@Test(priority=5)
	public void CoursePage() {
		LoginPage login = new LoginPage(driver);
		login.LinkCourse();
		login.switchToNewTab();
		try{
			Thread.sleep(2000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		String CMsg=login.getCoursePageMsg();
		System.out.println("Links Present on CoursePage"+login.MyLinks());
		System.out.println(CMsg);
	}
	
	
	
	
	
}
