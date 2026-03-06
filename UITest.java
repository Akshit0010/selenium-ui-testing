package seleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UITest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.flipkart.com");

        driver.manage().window().maximize();

        driver.findElement(By.name("q")).sendKeys("Laptop");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        System.out.println("Test Executed Successfully");

        driver.quit();
    }
}