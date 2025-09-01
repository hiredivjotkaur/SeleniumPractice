package seleniumbasics;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class InvokeMultipleWindowAndTab {
    public static void main(String[] args) {
        try{
            // create web driver instance
            WebDriver driver = new ChromeDriver();
            driver.get("https://rahulshettyacademy.com/angularpractice/");
            // maximize the browser
            driver.manage().window().maximize();
            // implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // invoke second browser
            driver.switchTo().newWindow(WindowType.TAB);
            // shift focus
            Set<String> s = driver.getWindowHandles();
            Iterator<String> it = s.iterator();
            String parent = it.next();
            String child = it.next();
            // switch to child window
            driver.switchTo().window(child);

            // launch site in second tab
            driver.get("https://www.rahulshettyacademy.com");

            // take partial screenshot of particular element
            WebElement text = driver.findElement(By.cssSelector("div[class='header-upper'] div[class=\"clearfix\"]"));

            File f = text.getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(f, new File("C:\\Users\\Divjot.Kaur\\Downloads\\inputElement.png"));

            // get width and height of an element
            System.out.println(text.getRect().getDimension().getHeight());
            System.out.println(text.getRect().getDimension().getWidth());

            driver.switchTo().window(parent);

            Thread.sleep(1000);
            driver.quit();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
