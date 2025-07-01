package PomPractice;

import org.testng.Assert;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



public class LoginTest {
	WebDriver driver;
	
	@BeforeMethod
	
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	
	public void ValidLogin() {
		LoginPage loginPage=new LoginPage(driver);
		 HomePage homePage = loginPage.loginValidUser("student", "Password123");
	        String heading = homePage.getHeadingText();
	        Assert.assertEquals(heading,"Logged In Successfully");
	}

}
