package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestClass {
	WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
	}
	
	@Test 
	public void Valid() {
		PageClass login=new PageClass(driver);
		login.Create("Akshay", "akshay@413", "15556","Hi Everyone, welcome to my youtube channel");
	    
	}

//	@AfterMethod
//	public void finish() {
//		driver.quit();
//	}
}
