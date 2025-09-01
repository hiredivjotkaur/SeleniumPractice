package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

public class Synchronization {
    public static void implicit(WebDriver driver){
        // implicit wait of 5 seconds
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(By.cssSelector("div#start button")).click();
        System.out.println(driver.findElement(By.cssSelector("div#finish h4")).getText());
    }
    public static void webdriverWait(WebDriver driver){
        driver.findElement(By.cssSelector("div#start button")).click();
        // explicit wait of 5 seconds
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
        w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div#finish h4")));
        System.out.println(driver.findElement(By.cssSelector("div#finish h4")).getText());
    }
    public static void fluentwait(WebDriver driver){
        driver.findElement(By.cssSelector("div#start button")).click();
        Wait<WebDriver> w = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);

        WebElement e = w.until(new Function<WebDriver, WebElement>(){
            public WebElement apply(WebDriver driver){
                if(driver.findElement(By.cssSelector("div#finish h4")).isDisplayed()){
                    return driver.findElement(By.cssSelector("div#finish h4"));
                }
                else{
                    return null;
                }
            }
        });
        System.out.println(driver.findElement(By.cssSelector("div#finish h4")).getText());
    }
    public static void main(String[] args) {
        try{
            WebDriver driver = new ChromeDriver();
            // launch url
            driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
            // maximize the browser
            driver.manage().window().maximize();
            // print title & url
            System.out.println(driver.getTitle());
            System.out.println(driver.getCurrentUrl());

//            implicit(driver);
//            webdriverWait(driver);
            fluentwait(driver);
            //close the browser
            driver.close();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
