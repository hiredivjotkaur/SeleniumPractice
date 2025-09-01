package seleniumbasics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Alerts {
    public static void alertHandling(WebDriver driver){
        // enter your name
        driver.findElement(By.id("name")).sendKeys("abc");
        //click on alert
        driver.findElement(By.id("alertbtn")).click();
        // handle alert // get text & accept
        System.out.println(driver.switchTo().alert().getText());
        driver.switchTo().alert().accept();

        //click on confirm button // confirmation alert
        driver.findElement(By.id("confirmbtn")).click();
        System.out.println(driver.switchTo().alert().getText());
        driver.switchTo().alert().dismiss();

    }
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());

        alertHandling(driver);
        driver.quit();
    }
}
