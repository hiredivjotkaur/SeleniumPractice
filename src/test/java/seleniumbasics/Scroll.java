package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class Scroll {
    public static void scroll(WebDriver driver) throws InterruptedException {
        // scroll using xpath
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(0)",driver.findElement(By.xpath("//div[@class='tableFixHead']")));

        Thread.sleep(2000);
        // scroll internal table using css locators
        js.executeScript("document.querySelector(\"div.tableFixHead\").scrollTop=2000");

        //fetch data from table and add all values
        int sum=0;
        List<WebElement> values = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
        for(int i=0; i<values.size(); i++){
            String s = values.get(i).getText();
            Integer v = Integer.parseInt(s);
            sum+=v;
        }
        System.out.println(sum);

        // take total amount and split it and get value only
        String totalAmount = driver.findElement(By.cssSelector("div.totalAmount")).getText();
        String amount[] = totalAmount.split(":");
        String finalValue = amount[1].trim();
        System.out.println(finalValue);

        Assert.assertEquals(sum, Integer.parseInt(finalValue));
    }
    public static void assignment(WebDriver driver){
        // scroll till table
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500)");

        // locate table
        WebElement table = driver.findElement(By.xpath("//legend[contains(text(),'Web')]/following-sibling::table"));
        List<WebElement> rows = driver.findElements(By.tagName("tr"));
        System.out.println("total rows : "+rows.size());
        int count=0;
        for(int i=0; i<rows.size(); i++){
            List<WebElement> columns = rows.get(i).findElements(By.tagName("td"));
            count = columns.size();
        }
        System.out.println(count-1);

        // print 2 row
        WebElement row = driver.findElement(By.cssSelector("table[name='courses'] tr:nth-child(3)"));
        List<WebElement> columns = row.findElements(By.tagName("td"));
        for(int i=0; i<columns.size(); i++){
            String s = columns.get(i).getText();
            System.out.println(s);
        }
    }
    public static void main(String[] args) {
        try{
            WebDriver driver = new ChromeDriver();
            // launch
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");
            // maximize
            driver.manage().window().maximize();
            //implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//            scroll(driver);
            assignment(driver);

            Thread.sleep(2000);
            //close browser
            driver.quit();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
