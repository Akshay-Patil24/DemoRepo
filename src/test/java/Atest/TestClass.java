package Atest;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import APage.DropDown;
import APage.PageClass;
import APage.PracticeClass;
import APage.checkBox;
import Base.BaseClass;

public class TestClass extends BaseClass {

	
	

	@Test()
	public  void ValidateLogin() {
		PageClass page=new PageClass(driver);
		page.LoginName("aksnhhbbhj");
		page.PassEmail("jbhbha");
		page.Phoneinp("5446455");
		page.Address("vhjsvjadksavbcajcjamsdahmdajdahg");
		
	}
	@Test 
	public void ValidateRadio() {
		PracticeClass prctclss=new PracticeClass(driver);
		prctclss.radioBtnHandle();
	}
	@Test 
	public void ValidateSelect() {
		checkBox chk=new checkBox(driver);
		chk.SelectCheck();
	}
	
	@Test 
	public void ValidateDropDown() {
		DropDown drpdwn=new DropDown(driver);
		drpdwn.ClickBtn();
		drpdwn.SelectAll();
		drpdwn.SelectColors();
		drpdwn.SelectList();
	}
}
