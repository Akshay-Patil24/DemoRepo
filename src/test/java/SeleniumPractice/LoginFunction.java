package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginFunction {

	WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--start-maximized");
		//launching WebDriver
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://automationexercise.com/login");
		//Input Data
		driver.findElement(By.xpath("//input[@name=\"email\"]")).sendKeys("aakshay2000p@gamil.com");
		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("Akshay@2803");
		
		//click on submit button
		driver.findElement(By.xpath("//button[@class=\"btn btn-default\"]")).click();
      //Invalid text capture
	   WebElement el=driver.findElement(By.xpath("//p[contains(text(),'Your email')]"));
	
	   System.out.println(el.getText());
	   
	   Thread.sleep(2000);
	   driver.findElement(By.xpath("//input[@name=\"name\"]")).sendKeys("Mahesh");
	   driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]")).sendKeys("MaheshK2000p@gmail.com");
	   
	   driver.findElement(By.xpath("//button[@data-qa=\"signup-button\"]")).click();
	   
	}

}
