package TestLogin;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class LoginTestDDT {

    public static void main(String[] args) {
        // Load Excel file
        ExcelUtilit excel = new ExcelUtilit("C:\\Automation\\Workplace\\JavaSelenium\\seleniumWeb\\testdata\\Test Login.xlsx", "Login");

        int rowCount = excel.getRowCount();
       System.out.println(rowCount);
        for (int i = 1; i < rowCount; i++) { // skip header
            String username = excel.getCellData(i, 5);
            String password = excel.getCellData(i, 5);
       System.out.println(username);
       
            WebDriver driver = new ChromeDriver();
            driver.get("https://practicetestautomation.com/practice-test-login/");

            driver.findElement(By.id("username")).sendKeys(username);
            driver.findElement(By.id("password")).sendKeys(username);
            driver.findElement(By.id("submit")).click();

            try {
                Thread.sleep(2000);
                if (username.equals("student") && password.equals("Password123")) {
                    boolean result = driver.getCurrentUrl().contains("logged-in-successfully");
                    System.out.println("Login Test Passed for: " + username);
                } else {
                    String error = driver.findElement(By.id("error")).getText();
                    System.out.println("Login Failed as expected for: " + username + " → " + error);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            driver.quit();
        }
    }
}
