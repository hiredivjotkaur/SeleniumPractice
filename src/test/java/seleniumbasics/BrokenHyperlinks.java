package seleniumbasics;

import com.google.common.hash.HashingOutputStream;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class BrokenHyperlinks {
    public static void main(String[] args) {

        try{
            WebDriver driver = new ChromeDriver();
            // launch browser
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");
            // maximize
            driver.manage().window().maximize();
            // implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // scroll down the page
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0,2000)");

            // first handle external url
            WebElement restAPI = driver.findElement(By.cssSelector("a[href*='restapi']"));
            String restURL = restAPI.getDomAttribute("href");

            // handle response code
            HttpURLConnection connect = (HttpURLConnection) new URL(restURL).openConnection();
            connect.setRequestMethod("HEAD");
            connect.connect();
            System.out.println(connect.getResponseCode());

            // handle broken hyperlink
            WebElement brokenUrl = driver.findElement(By.cssSelector("a[href*='brokenlink']"));
            String brokenLink = brokenUrl.getDomAttribute("href");
            HttpURLConnection connect2 = (HttpURLConnection) new URL(brokenLink).openConnection();
            connect2.setRequestMethod("HEAD");
            connect2.connect();
            System.out.println(connect2.getResponseCode());
            SoftAssert a = new SoftAssert();

            Thread.sleep(2000);

            // validate all links in footer to see how many broken links are there
//            List<WebElement> links = driver.findElements(By.xpath("//li[@class='gf-li']/a"));
//            for(WebElement link : links){
//                String url = link.getDomAttribute("href");
//                HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
//                c.setRequestMethod("HEAD");
//                c.connect();
//                int responseCode = c.getResponseCode();
//                a.assertTrue(responseCode<400, link.getText());
//            }
//            a.assertAll();

             driver.quit();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
