package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class HandleWindow {
    public static void handleWindow(WebDriver driver){
        // click on link which will open new tab/window
        driver.findElement(By.cssSelector("a[href$='documents-request']")).click();
        Set<String> window = driver.getWindowHandles();
        Iterator<String> i = window.iterator();
        String parent = i.next();
        String child = i.next();
        //move focus to child
        driver.switchTo().window(child);

        // get the email
        String email = driver.findElement(By.cssSelector("a[href*='mail']")).getText();
        System.out.println(email);

        // move focus to parent
        driver.switchTo().window(parent);
        // enter email
        driver.findElement(By.id("username")).sendKeys(email);
    }
    public static void main(String[] args) {
        try{
            WebDriver driver = new ChromeDriver();
            // launch browser
            driver.get("https://rahulshettyacademy.com/loginpagePractise/");
            // maximize the browser
            driver.manage().window().maximize();
            // implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            // get url & title
            System.out.println(driver.getCurrentUrl());
            System.out.println(driver.getTitle());

            // call method
            handleWindow(driver);
            Thread.sleep(3000);
            //close browser
            driver.quit();

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
