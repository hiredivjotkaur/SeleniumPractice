package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class HandleWindowAssignment {
    public static void handleWindow(WebDriver driver){
        // scroll to multiple window element
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();",driver.findElement(By.cssSelector("a[href='/windows']")));
        // click on multiple windows
        driver.findElement(By.cssSelector("a[href='/windows']")).click();
        // click on new window
        driver.findElement(By.cssSelector("a[href='/windows/new']")).click();
        // handle window
        Set<String> window = driver.getWindowHandles();
        // iterate
        Iterator<String> e = window.iterator();
        String parent = e.next();
        String child = e.next();
        // switch focus to child
        driver.switchTo().window(child);
        // print data and validate
        System.out.println(driver.findElement(By.tagName("h3")).getText());
        Assert.assertEquals(driver.findElement(By.tagName("h3")).getText(), "New Window");

        //switch focus to parent
        driver.switchTo().window(parent);
        // print data & validate
        System.out.println(driver.findElement(By.tagName("h3")).getText());
        Assert.assertEquals(driver.findElement(By.tagName("h3")).getText(), "Opening a new window");

    }
    public static void main(String[] args) {
        try{
            WebDriver driver = new ChromeDriver();
            // launch browser
            driver.get("https://the-internet.herokuapp.com/");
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
