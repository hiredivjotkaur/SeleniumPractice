package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class Links {
    public static void linkCount(WebDriver driver) throws InterruptedException {
        // return count of all the links on webpage
        List<WebElement> totalLinks = driver.findElements(By.tagName("a"));
        System.out.println(totalLinks.size());

        // return the total links present in footer
        WebElement footer = driver.findElement(By.cssSelector("div#gf-BIG"));
        List<WebElement> footerLink = driver.findElements(By.tagName("a"));
        System.out.println(footerLink.size());

        // return the total links present in one section of footer
        WebElement section = footer.findElement(By.xpath("//li[@class='gf-li']/parent::ul"));
        List<WebElement> sectionLink = section.findElements(By.tagName("a"));
        System.out.println(sectionLink.size());

        for(int i=0;i<sectionLink.size(); i++){
            String value = Keys.chord(Keys.CONTROL, Keys.ENTER);
            section.findElements(By.tagName("a")).get(i).sendKeys(value);
            Thread.sleep(2000);

        }
        Set<String> w = driver.getWindowHandles();
        Iterator<String> it = w.iterator();
        while(it.hasNext()){
            driver.switchTo().window(it.next());
            System.out.println(driver.getTitle());
        }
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

            linkCount(driver);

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
