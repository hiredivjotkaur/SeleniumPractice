package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HandleCalender {
    public static void handleCalender(WebDriver driver) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String d = "29"; String m= "September"; String year = "2001";
        //click on calendar
        driver.findElement(By.cssSelector(".react-date-picker__calendar-button")).click();

        // click on month
        driver.findElement(By.cssSelector("span[class$='labelText--from']")).click();
        //click on year
        driver.findElement(By.cssSelector("span[class$='labelText--from']")).click();
        // move two times back
        driver.findElement(By.cssSelector("button[class$='prev-button']")).click();
        driver.findElement(By.cssSelector("button[class$='prev-button']")).click();

        // select year
        List<WebElement> years =driver.findElements(By.cssSelector("button[class$='years__year']"));
        for(int i=0; i<years.size(); i++){
            String yearSelect = years.get(i).getText();
            if(yearSelect.equals(year)){
                wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(driver.findElements(By.cssSelector("button[class$='years__year']")).get(i))));
                driver.findElements(By.cssSelector("button[class$='years__year']")).get(i).click();
                break;
            }
        }
        Thread.sleep(2000);
        //select month
        List<WebElement> month = driver.findElements(By.cssSelector("button[class$='months__month']"));
        for(int i=0; i< month.size(); i++){
            String monthValue = month.get(i).getText();
            if(monthValue.equals(m)){
                System.out.println(driver.findElements(By.cssSelector("button[class$='months__month']")).get(i).getText());
                driver.findElements(By.cssSelector("button[class$='months__month']")).get(i).click();
                break;
            }
        }
        Thread.sleep(2000);
        List<WebElement> date = driver.findElements(By.cssSelector("button.react-calendar__month-view__days__day"));
        for(int i=0; i<date.size(); i++){
            String value = date.get(i).getText();
            if(value.equals(d)){
                driver.findElements(By.cssSelector("button.react-calendar__month-view__days__day")).get(i).click();
                break;
            }
        }
        System.out.println(driver.findElement(By.cssSelector("input[name='date']")).getDomAttribute("value"));

    }
    public static void main(String[] args) {
        try{
            WebDriver driver = new ChromeDriver();
            // launch browser
            driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
            // maximize the browser
            driver.manage().window().maximize();
            // implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            // print title & current url
            System.out.println(driver.getTitle());
            System.out.println(driver.getCurrentUrl());

            handleCalender(driver);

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
