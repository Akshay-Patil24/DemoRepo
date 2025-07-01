package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PageClass extends BaseClass{

	public PageClass(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy (id="name")
	WebElement usernameInput;
	
	@FindBy (id="email")
	WebElement EmailInput;
	
	@FindBy(id="phone")
	WebElement phoneInput;
	
	@FindBy (id="textarea")
	WebElement myText;
	
	@FindBy(id="male")
	WebElement radioBtnMale;
	@FindBy(id="female")
	WebElement radioBtnFemale;
	
	public void AllElement( String user,String mail,String phn,String textArea) {
		usernameInput.sendKeys(user);
		EmailInput.sendKeys(mail);
		phoneInput.sendKeys(phn);
		myText.sendKeys(textArea);
	}
	public void myRadioBtn() {
	    radioBtnMale.click(); // Select male first
	    try {
	        Thread.sleep(3000); // Wait for 3 seconds (3000 milliseconds)
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	    radioBtnFemale.click(); // Then select female
	}

	
	public void Create(String user,String mail,String phn,String textArea ) {
		AllElement(user, mail, phn,textArea);
		myRadioBtn();
	}

}
