package seleniumbasics;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

public class Miscellaneous {

    public static void main(String[] args) {
        try{
            // handle ssl cerifications
            ChromeOptions options = new ChromeOptions();
            options.setAcceptInsecureCerts(true);

            WebDriver driver = new ChromeDriver();
            // launch url
            driver.get("https://expired.badssl.com/");
            // maximize
            driver.manage().window().maximize();
            // implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            System.out.println(driver.getTitle());
            System.out.println(driver.getCurrentUrl());

            // delete all cookies
            driver.manage().deleteAllCookies();

            // for custom cookies
//            driver.manage().deleteCookieNamed("");

            // take a screenshot
            File f = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(f,new File("C:\\Users\\Divjot.Kaur\\Downloads\\screenshot.png"));

            // close the browser
            driver.quit();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
