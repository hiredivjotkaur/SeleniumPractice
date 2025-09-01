package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Locators {
    public static void main(String[] args) {
        try{
            WebDriver driver = new ChromeDriver();
            // launch site
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");
            // print title & current url
            System.out.println(driver.getTitle());
            System.out.println(driver.getCurrentUrl());

            // implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            // maximize the screen
            driver.manage().window().maximize();

            // locate using axes method - locate practice
            String practiceValue = driver.findElement(By.xpath("//*[text()='Login']//preceding-sibling::button")).getText();
            System.out.println(practiceValue);

            // locate by child
            String home = driver.findElement(By.xpath("//a[contains(@href,'rahul')]//child::button[@class='btn btn-primary']")).getText();
            System.out.println(home);

            // locate by parent
            driver.findElement(By.xpath("//*[@class='btn btn-primary']//parent::a")).click();

            // locate by preceding
            driver.findElement(By.xpath("//a[@class='new-navbar-highlighter']//preceding::a[@href='/' and text()='Home']")).click();

            //locate by following
            driver.findElement(By.xpath("//*[@class='theme-btn']//following::a[contains(@class,'register')]")).click();

            // locate by descendant
            driver.findElement(By.xpath("//*[@role='button']/descendant::a")).click();

            //locate by ancestor & preceding sibling
            String value=driver.findElement(By.xpath("//*[@type='checkbox']//ancestor::div[@id='otp-signup']/preceding-sibling::h3")).getText();
            System.out.println(value);

            //close the browser
            driver.quit();
        }

        catch(Exception e){
            e.printStackTrace();
        }
    }
}
