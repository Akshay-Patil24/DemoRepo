package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		 WebDriver driver=new ChromeDriver();
		 driver.get("https://testautomationpractice.blogspot.com/");
		 driver.manage().window().maximize();
		 
		WebElement inp= driver.findElement(By.id("name"));
		 inp.sendKeys("Onkar");
		 
		List<WebElement> cls =driver.findElements(By.className("form-check-input"));
		
		cls.size();
		
		for (WebElement el : cls) {
		    if (el.isEnabled()) {
		        el.click();
		    } else {
		        System.out.println("Checkbox is disabled: " + el.getAttribute("value"));
		    }
		}
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
	System.out.println(links.size());	
	
	for(WebElement el:links ) {
		System.out.println(el.getAttribute("href"));
	}
     driver.findElement(By.name(""));
	
	}

}
