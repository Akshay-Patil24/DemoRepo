package SeleniumPractice;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScr {
 public static void main(String[] args) throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");
	
	
	
	TakesScreenshot takesSrc=(TakesScreenshot) driver;
	File src=takesSrc.getScreenshotAs(OutputType.FILE);
	
	File file=new File("C:\\Automation\\NewProject\\ExcelData\\Src.png");
	
	FileUtils.copyFile(src, file);
	System.out.println("ScreenShot successFully done");
	driver.quit();
}
}
