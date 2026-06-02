package APage;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class checkBox {

	WebDriver driver;
	
	public checkBox(WebDriver driver) {
		this.driver=driver;
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//div[@class=\"form-check form-check-inline\"]//input[@type=\"checkbox\"]")
	List<WebElement> boxes;
	
	
  
	public void SelectCheck() {
		for (int i = 3; i <= 6; i++) {
	        boxes.get(i).click();
	    }
		}
}


