package SeleniumPractice;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandle {
    public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("newTabBtn")).click();
		driver.findElement(By.cssSelector(".bmc-btn")).click();
		Set<String> allWindow=driver.getWindowHandles();
		Iterator<String> iterator =allWindow.iterator();
		
		String mainWindow=iterator.next();
		
		String secondWindow=iterator.next();
		
		driver.switchTo().window(secondWindow);
		
	}
}
