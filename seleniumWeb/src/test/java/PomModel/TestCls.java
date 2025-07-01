package PomModel;


import org.apache.logging.log4j.plugins.util.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import PomPractice.HomePage;

public class TestCls {
    WebDriver driver;
    
    @BeforeMethod 
    
    public  void setUp() {
    	driver=new ChromeDriver();
    	driver.get("https://www.saucedemo.com/");
    	driver.manage().window().maximize();
    }
    @Test
    public void InValidLogin() {                     
    	LoginPage login=new LoginPage(driver);
    	login.HomePage("Akshay", "123");
    	String errorMessage = login.getError();
    	System.out.println(errorMessage);
    }
    
    @Test
    public void ValidLogin() {
    	LoginPage login=new LoginPage(driver);
    	login.HomePage("problem_user", "secret_sauce");
    }
    
   
}
