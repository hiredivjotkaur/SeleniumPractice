package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

import java.time.Duration;

public class LaunchBrowser {
    public static void main(String[] args) {
        try {
            WebDriver driver = new ChromeDriver();
            driver.get("https://rahulshettyacademy.com/locatorspractice/");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println(driver.getTitle());
            System.out.println(driver.getCurrentUrl());
            // locate username by id
            driver.findElement(By.id("inputUsername")).sendKeys("rahul");
            // locate password by name
            driver.findElement(By.name("inputPassword")).sendKeys("hello123");
            // locate submit by class name
            driver.findElement(By.className("signInBtn")).click();

            // get error
            System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
            Assert.assertEquals(driver.findElement(By.cssSelector("p.error")).getText(), "* Incorrect username or password");

            // click on forgot pass by using linked text/ partial linked text
            driver.findElement(By.partialLinkText("Forgot your")).click();

            //click on name using xpath
            driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("John");
            // enter pass using indexing
            driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("John@gmail.com");
            // enter phone no
            driver.findElement(By.xpath("//form/input[3]")).sendKeys("1231231233");
            // click on reset button
            driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();
            // get the text
            String getValue = driver.findElement(By.cssSelector("p.infoMsg")).getText();
            String getPassword[] = getValue.split("'");
            String finalPass = getPassword[1].trim();
            System.out.println(finalPass);
            //validate the value
            Assert.assertEquals(finalPass, "rahulshettyacademy");
            // click on login button
            driver.findElement(By.xpath("//*[contains(@class,'login-btn')]")).click();

            Thread.sleep(2000);
            // land on login page
            driver.findElement(By.id("inputUsername")).sendKeys("rahul");
            driver.findElement(By.name("inputPassword")).sendKeys(finalPass);

            // check radio buttons
            driver.findElement(By.cssSelector("input#chkboxOne")).click();
            driver.findElement(By.cssSelector("input#chkboxTwo")).click();

            // click on submit
            driver.findElement(By.cssSelector(".submit")).click();

            // get value and validate
            String validate=driver.findElement(By.cssSelector("p[style^='color']")).getText();
            System.out.println(validate);
            Assert.assertEquals(validate,"You are successfully logged in.");

            // logout
            driver.findElement(By.cssSelector("div button")).click();

            Thread.sleep(3000);
            driver.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
