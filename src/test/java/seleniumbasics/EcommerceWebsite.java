package seleniumbasics;

import net.bytebuddy.pool.TypePool;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class EcommerceWebsite {
    public static void addItem(WebDriver driver){
        String veg = "Carrot";
        List<WebElement> items = driver.findElements(By.cssSelector("h4.product-name"));
        for(int i=0; i<items.size(); i++){
            String value = items.get(i).getText(); // Carrot - 1kg
            String arr[] = value.split("-");
            String finalValue = arr[0].trim(); // Carrot, Cucumber, Tomato
            if(finalValue.contains(veg)){
                System.out.println(finalValue);
                driver.findElements(By.cssSelector("a.increment")).get(i).click();
                driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
                break;
            }

        }
    }
    public static void goToCart(WebDriver driver){
        try{
            // click on cart
            driver.findElement(By.cssSelector("a.cart-icon")).click();
            // click on proceed to checkout
            driver.findElement(By.cssSelector("div[class^='cart-preview'] div button")).click();
            // enter promo code
            driver.findElement(By.className("promoCode")).sendKeys("rahulshettyacademy");
            // click on apply
            driver.findElement(By.className("promoBtn")).click();
            // get the success message
            // explicit wait
            WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
            w.until(ExpectedConditions.visibilityOfElementLocated(By.className("promoInfo")));
            System.out.println(driver.findElement(By.className("promoInfo")).getText());
            // Assert
            Assert.assertEquals(driver.findElement(By.className("promoInfo")).getText(), "Code applied ..!");
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void addItems(WebDriver driver){
        String items[] = {"Carrot","Cucumber","Beetroot"};
        List<String> itemList = Arrays.asList(items);
        List<WebElement> e = driver.findElements(By.cssSelector("h4.product-name"));
        for(int i=0; i<e.size(); i++){
            String value = e.get(i).getText(); // Carrot - 1kg
            String arr[] = value.split("-");
            String finalValue = arr[0].trim(); // Carrot, Brinjal, Tomato
            if(itemList.contains(finalValue)){
                System.out.println(itemList);
                // increment
                driver.findElements(By.cssSelector("a.increment")).get(i).click();
                // add to cart
                driver.findElements(By.xpath("//*[@class='product-action']/button")).get(i).click();
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        // launch browser
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        // maximize the browser
        driver.manage().window().maximize();
        // implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        // print title
        System.out.println(driver.getTitle());
        // print url
        System.out.println(driver.getCurrentUrl());

        // call method
//        addItem(driver);
        addItems(driver);
        goToCart(driver);
        //wait 2 sec
        Thread.sleep(6000);

        // close all the browsers
        driver.quit();
    }
}
