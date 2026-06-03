package Atest;


import org.testng.annotations.Test;

import APage.DatePicker;
import Base.BaseClass;

public class DatePickerTestClass extends BaseClass {

	
	@Test
	public void ValidateDate() {
		DatePicker datepicker=new DatePicker(driver);
		datepicker.DateBtn();
		datepicker.DateBtnNext();
	}
}
