package APage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BaseClass;
import junit.framework.Assert;

public class PracticeClass extends BaseClass {
 
	WebDriver driver;
	
	public  PracticeClass(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	@FindBy(xpath="//input[@id=\"male\"]")
	WebElement MaleBtn;
	
	@FindBy(xpath="//input[@id=\"female\"]")
	WebElement FemaleBtn;
	
	
	
	public void radioBtnHandle() {
		WebElement TextBtn=driver.findElement(By.xpath("(//label[@class=\"form-check-label\"])[1]"));
		String Text1=TextBtn.getText();
		if(Text1.equalsIgnoreCase("Male")) {
		MaleBtn.click();
		Assert.assertTrue(MaleBtn.isDisplayed());
		}
		else {
		FemaleBtn.click();
		}
	}
}
