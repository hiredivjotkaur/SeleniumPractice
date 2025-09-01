package seleniumbasics;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.time.Duration;

public class Assignment {
    public static void basicOperations(WebDriver driver){
        String v="option2";
        // select checkbox
        driver.findElement(By.cssSelector("input[value='"+v+"']")).click();
        // get the text
        System.out.println(driver.findElement(By.xpath("//input[@value='"+v+"']/parent::label")).getText());

        //handle dropdown
        Select s = new Select(driver.findElement(By.id("dropdown-class-example")));
        s.selectByValue(v);
        System.out.println(s.getFirstSelectedOption().getText());

        // use same text in alerts
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value='"+v+"';",driver.findElement(By.xpath("//*[@id='name']")));

        // click on alert
        driver.findElement(By.id("alertbtn")).click();

        // handle alert
        Alert a = driver.switchTo().alert();

        // print and validate text present
        String str = a.getText();
        System.out.println(str);
        System.out.println(str.contains(v));
    }
    public static void main(String[] args) {
        try{
            WebDriver driver = new ChromeDriver();
            // launch browser
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");
            // maximize the browser
            driver.manage().window().maximize();
            // implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            // print title & current url
            System.out.println(driver.getTitle());
            System.out.println(driver.getCurrentUrl());

            basicOperations(driver);

            // wait 2 sec
            Thread.sleep(2000);
            // close browser
            driver.quit();

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
