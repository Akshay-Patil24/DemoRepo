package PomPractice;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Base{
	

	

	    public HomePage(WebDriver driver) {
	        super(driver);
	    }

	    @FindBy(tagName = "h1")
	    WebElement heading;

	    public String getHeadingText() {
	        return heading.getText();
	    }
	


}
