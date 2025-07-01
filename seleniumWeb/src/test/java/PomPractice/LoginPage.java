package PomPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends Base{

	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
	
	   @FindBy(id = "username")
	    WebElement usernameInput;

	    @FindBy(id = "password")
	    WebElement passwordInput;

	    @FindBy(id = "submit")
	    WebElement loginButton;
	    
	    public void enterUsername(String username) {
	    	usernameInput.sendKeys(username);
	    }
	    
	    public void enterPassword(String password) {
	    	passwordInput.sendKeys(password);
	    }
	    public void clickLogin() {
	    	loginButton.click();
	    }
 
	    public HomePage loginValidUser(String username, String password) {
	        enterUsername(username);
	        enterPassword(password);
	        clickLogin();
	        return new HomePage(driver);
	    }
}
