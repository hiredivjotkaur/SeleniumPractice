package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class ActionsClass {
    public static void mouseOperation(WebDriver driver) throws InterruptedException {
        // hover on account & lists
        WebElement accounts = driver.findElement(By.cssSelector("div#nav-link-accountList"));

        // hover to an element
        // create Actions class object
        Actions a = new Actions(driver);
        a.moveToElement(accounts).build().perform();

        // right click
        a.contextClick(driver.findElement(By.cssSelector("a[href*='gift-cards']"))).build().perform();

        // double click
        a.doubleClick(driver.findElement(By.cssSelector("a[href$='prime_video']"))).build().perform();

        Thread.sleep(3000);
        // click and hold
        a.clickAndHold(driver.findElement(By.xpath("//div[contains(@class,'xwbxuK')]/descendant::a[@aria-label='Movies']"))).build().perform();
        Thread.sleep(3000);
    }
    public static void keyboardOperation(WebDriver driver){
        // enter text in search-box
        WebElement searchBox=driver.findElement(By.cssSelector("input#twotabsearchtextbox"));

        // enter all values in caps
        Actions action = new Actions(driver);
        //enter books in search
        driver.findElement(By.cssSelector("input#twotabsearchtextbox")).sendKeys("books");

        // select all & copy this text
        action.moveToElement(driver.findElement(By.cssSelector("input#twotabsearchtextbox")))
                        .keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).build().perform();
        action.moveToElement(driver.findElement(By.cssSelector("input#twotabsearchtextbox")))
                        .keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).build().perform();

        // move backspace
        driver.findElement(By.cssSelector("input#twotabsearchtextbox")).sendKeys(Keys.BACK_SPACE);

        // enter books in caps in search box using Actions class
        action.moveToElement(driver.findElement(By.cssSelector("input#twotabsearchtextbox")))
                .click().keyDown(Keys.SHIFT).sendKeys("books").keyUp(Keys.SHIFT).build().perform();
        //click on search
        driver.findElement(By.cssSelector("input#nav-search-submit-button")).click();

    }
    public static void main(String[] args) {
        try{
            WebDriver driver = new ChromeDriver();
            // launch browser
            driver.get("https://www.amazon.com");
            // maximize the browser
            driver.manage().window().maximize();
            // implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            // print title & url
            System.out.println(driver.getTitle());
            System.out.println(driver.getCurrentUrl());

//            mouseOperation(driver);
            keyboardOperation(driver);
            Thread.sleep(3000);
            // close browser
            driver.quit();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
