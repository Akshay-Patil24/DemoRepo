package SeleniumPractice;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SpecificElementSrc {
   public static void main(String[] args) throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");
	
	WebElement element=driver.findElement(By.xpath("//button[@name=\"start\"]"));
	
	File src=element.getScreenshotAs(OutputType.FILE);
	File file=new File("C:\\Automation\\NewProject\\ExcelData\\Src.png");
	
	FileUtils.copyFile(src, file);
	
	driver.quit();
	
}
}
