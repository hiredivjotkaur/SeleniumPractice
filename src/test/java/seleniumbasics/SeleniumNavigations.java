package seleniumbasics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class SeleniumNavigations {
    public static void main(String[] args) {
        try{
            WebDriver driver = new ChromeDriver();
            //implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // maximize the browser
            driver.manage().window().maximize();
            // launch browser
            driver.get("https://www.google.com");

            // use navigate method
            driver.navigate().to("https://www.rahulshettyacademy.com");

            // move back
            driver.navigate().back();
            //move forward
            driver.navigate().forward();
            //refresh the page
            driver.navigate().refresh();

            Thread.sleep(2000);
            driver.quit();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
