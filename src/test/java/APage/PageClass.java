package APage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BaseClass;

public class PageClass  extends BaseClass{
	
	

   

    public PageClass(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

	@FindBy(xpath="//input[@id=\"name\"]") 
	WebElement name;
	
	
	
	@FindBy(xpath="//input[@id=\"email\"]") 
	WebElement email;
	
	@FindBy(xpath="//input[@id=\"phone\"]") 
	WebElement phone;
	
	@FindBy(xpath="//textarea[@id=\"textarea\"]") 
	WebElement textArea;
	
	
	
	public void LoginName(String Name) {
		name.sendKeys(Name);
	}
	public void PassEmail(String Email) {
		email.sendKeys(Email);
	}
	public void Phoneinp(String Phone) {
		phone.sendKeys(Phone);
	}
	public void Address(String TextArea ) {
		textArea.sendKeys(TextArea);
	}
}
