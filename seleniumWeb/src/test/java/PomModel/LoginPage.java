package PomModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BaseClass {
    public LoginPage(WebDriver driver) {
		super(driver);
		
	}

	@FindBy(id="user-name")
	WebElement username;
    
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(id="login-button")
	WebElement submit;
	
	@FindBy(xpath = "//h3[starts-with(text(), 'Epic sadface:')]")
	WebElement error;
	
	public void enterUsername(String user) {
		username.sendKeys(user);
	}
	public void enterPass(String pass) {
		password.sendKeys(pass);
	}
	public String getError() {
		return error.getText();
	}
	public void submitPress() {
		submit.click();
	}
	
	
	public void HomePage(String user, String pass) {
		// TODO Auto-generated method stub
		enterUsername(user);
		enterPass(pass);
		submitPress();
		getError();
	}
    
    
}
