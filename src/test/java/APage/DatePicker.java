package APage;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DatePicker {

	
	
	WebDriver driver;
	
	public DatePicker(WebDriver driver) {
		this.driver = driver;
	    PageFactory.initElements(driver, this);
	}


	
	
	@FindBy(xpath="//table[@class=\"ui-datepicker-calendar\"]/descendant::td/a")
	List<WebElement> Dates;
	
	@FindBy(xpath="//div[@class=\"ui-datepicker-title\"]/span[@class=\"ui-datepicker-month\"]")
	WebElement Months;
	
	@FindBy(xpath="//div[@class=\"ui-datepicker-title\"]/span[@class=\"ui-datepicker-year\"]")
	WebElement Years;
	
	@FindBy(xpath="//span[text()='Prev']")
	WebElement Prev;
	
	@FindBy(xpath="//span[text()='Next']")
	WebElement Next;

	
	@FindBy(xpath="//input[@id=\"datepicker\"]")
	WebElement checkClick;
	
	public void DateBtn() {

	    checkClick.click();

	    while (true) {

	        String month = Months.getText();
	        String year = Years.getText();

	        if (month.equals("March") && year.equals("2024")) {
	            break;
	        }

	        Prev.click();
	    }

	    for (WebElement date : Dates) {

	        if (date.getText().equals("28")) {
	            date.click();
	            break;
	        }
	    }
	}
	public void DateBtnNext() {
	checkClick.click();
	
	while(true) {
		 String month = Months.getText();
	        String year = Years.getText();

	        if (month.equals("March") && year.equals("2027")) {
	            break;
	        }
	        Next.click();
	        
	      
	}
    for (WebElement date : Dates) {

        if (date.getText().equals("28")) {
            date.click();
            break;
        }
    
	}
}
}
