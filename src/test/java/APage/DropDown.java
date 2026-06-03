package APage;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
   
	WebDriver driver;
	
	public DropDown(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	
	@FindBy(xpath="//select[@id=\"country\"]")
	WebElement SelectBtn;
	
	@FindBy(xpath="//select[@id=\"country\"]/option")
	List<WebElement> AllSelect;
	
	@FindBy(xpath="//select[@id=\"colors\"]/option")
	List<WebElement> colors;
	
	@FindBy(xpath="//select[@id=\"animals\"]/option")
	List<WebElement>  List;
	
	
	public void ClickBtn() {
		SelectBtn.click();
	}
	public void SelectAll() {
		Select select=new Select(SelectBtn);
		for(WebElement option:AllSelect) {
			String text = option.getText();

	        if (text.equals("India")) {
	            option.click();

	        }

		}
	}
	public void SelectColors() {

	    for (WebElement color : colors) {

	        if (color.getText().equals("Green")) {
	            color.click();
	        }
	    }
	}
	public void SelectList() {
		for(WebElement EachList:List) {
			if(EachList.getText().equals("Lion")) {
				EachList.click();
			}
		}
	}
		
	}
	

