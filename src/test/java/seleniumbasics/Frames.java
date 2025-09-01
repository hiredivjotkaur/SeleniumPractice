package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class Frames {
    public static void handleFrame(WebDriver driver){
        // go inside frame
//        driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
        // another method
        driver.switchTo().frame(0);
        //Create Actions class
        Actions a = new Actions(driver);
//        drag and drop elements
        WebElement drag = driver.findElement(By.cssSelector("div#draggable"));
        WebElement drop = driver.findElement(By.cssSelector("div#droppable"));
        a.dragAndDrop(drag, drop).build().perform();
        // move out of the frame
        driver.switchTo().defaultContent();
        //check by printing some value
        System.out.println(driver.findElement(By.cssSelector("p.desc")).getText());
    }
    public static void main(String[] args) {
        try{
            WebDriver driver = new ChromeDriver();
            // launch browser
            driver.get("https://jqueryui.com/droppable/");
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
