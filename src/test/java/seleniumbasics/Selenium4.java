package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class Selenium4 {
    public static void main(String[] args) {
        try{
            WebDriver driver = new ChromeDriver();
            // launch browser
            driver.get("https://rahulshettyacademy.com/angularpractice/");
            // maximize & implicit wait
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            WebElement name = driver.findElement(By.cssSelector("input[name='name']"));
            System.out.println(driver.findElement(with(By.tagName("label")).above(name)).getText());

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0,500)");

            WebElement radioButton = driver.findElement(By.cssSelector("input#inlineRadio2"));
            driver.findElement(with(By.tagName("input")).toLeftOf(radioButton)).click();
            Thread.sleep(3000);

            driver.quit();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
