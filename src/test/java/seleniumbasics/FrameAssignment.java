package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class FrameAssignment {
    public static void handleFrame(WebDriver driver){
        // scroll till nested frame text
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();",driver.findElement(By.cssSelector("a[href='/nested_frames']")));
        // click on nested frames
        driver.findElement(By.cssSelector("a[href='/nested_frames']")).click();
        // switch to top frame
        driver.switchTo().frame(driver.findElement(By.name("frame-top")));

        // switch to frame having text-middle
        driver.switchTo().frame(1);

        // print the data inside it
        System.out.println(driver.findElement(By.cssSelector("div[id='content']")).getText());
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
            handleFrame(driver);
            Thread.sleep(3000);
            //close browser
            driver.quit();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
