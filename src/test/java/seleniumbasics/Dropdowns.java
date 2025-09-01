package seleniumbasics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class Dropdowns {
    public static void staticDropdowns(WebDriver driver) {
        //locate dropdown
        WebElement e = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
        e.click();
        Select s = new Select(e);
//        s.selectByVisibleText("USD");
//        s.selectByIndex(1);
        s.selectByValue("AED");
        System.out.println(s.getFirstSelectedOption().getText());
    }

    public static void passengerDropdown(WebDriver driver) {
        driver.findElement(By.cssSelector("div#divpaxinfo")).click();
        // move adult 3 times
        for (int i = 1; i < 3; i++) {
            driver.findElement(By.id("hrefIncAdt")).click();
        }
        //click on done
        driver.findElement(By.cssSelector("input[value='Done']")).click();
        // get the value and validate
        System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
        Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "3 Adult");
    }

    public static void dynamicDropdowns(WebDriver driver) {
        try {
            // click 'from'
            driver.findElement(By.cssSelector("input[name='ctl00_mainContent_ddl_originStation1_CTXT']")).click();
            // select hubli
            driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_originStation1_CTNR']/descendant::a[@value='HBX']")).click();

            // select "to" value, select Pune
            driver.findElement(By.xpath("//*[@id='ctl00_mainContent_ddl_destinationStation1_CTNR']/descendant::a[@value='PNQ']")).click();

            // depart date
            driver.findElement(By.cssSelector("a[class*=ui-state-active]")).click();
            //print selected  value
            System.out.println(driver.findElement(By.xpath("//*[@id='view_fulldate_id_1']")).getText());
            if (driver.findElement(By.xpath("//span[@id='view_fulldate_id_2']/preceding-sibling::button[@class='ui-datepicker-trigger']")).isEnabled()) {
                System.out.println("it is diabled");
            } else {
                System.out.println("its enabled");
            }

            Thread.sleep(3000);
            // handle radio button - click on round trip
            driver.findElement(By.xpath("//*[@value='RoundTrip'][1]")).click();
            System.out.println(driver.findElement(By.xpath("//*[@value='RoundTrip'][1]")).isSelected());

            //click on return date
            System.out.println((driver.findElement(By.xpath("//span[@id='view_fulldate_id_2']/preceding-sibling::button[@class='ui-datepicker-trigger']")).isEnabled()));
            driver.findElement(By.xpath("//span[@id='view_fulldate_id_2']/preceding-sibling::button[@class='ui-datepicker-trigger']")).click();
            driver.findElement(By.xpath("//a[contains(@class,'ui-state-active')]")).click();
            //print selected value
            System.out.println(driver.findElement(By.xpath("//*[@id='view_fulldate_id_2']")).getText());
            Thread.sleep(2000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void autoSuggestiveDropdowns(WebDriver driver) {
        try {
            String value = "India";
            WebElement e = driver.findElement(By.cssSelector("input#autosuggest"));
            e.click();
            e.sendKeys("ind");
            List<WebElement> country = driver.findElements(By.xpath("//li/a[@class='ui-corner-all']"));
            for (int i = 0; i < country.size(); i++) {
                String option = country.get(i).getText();
                System.out.println(option);
                Thread.sleep(3000);

                if (option.equalsIgnoreCase(value)) {
                    Thread.sleep(3000);
//                  driver.findElement(By.cssSelector("a.ui-corner-all")).click();
                    country.get(i).click();
                    Thread.sleep(3000);
                    System.out.println(driver.findElement(By.cssSelector("input#autosuggest")).getText());
                    Thread.sleep(2000);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void handlingCheckBox(WebDriver driver) {
        try {
            driver.findElement(By.cssSelector("input#ctl00_mainContent_chk_SeniorCitizenDiscount")).click();
            if (driver.findElement(By.cssSelector("input#ctl00_mainContent_chk_SeniorCitizenDiscount")).isSelected()) {
                System.out.println("value is selected");
            } else {
                System.out.println("value is not selected");
            }
            // find all the checkbox
            int size = driver.findElements(By.xpath("//*[@type='checkbox']")).size();
            System.out.println("count of checkbox : " + size);
            Assert.assertTrue(driver.findElement(By.cssSelector("input#ctl00_mainContent_chk_SeniorCitizenDiscount")).isSelected());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        try {
            WebDriver driver = new ChromeDriver();
            driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
            dynamicDropdowns(driver);
            Thread.sleep(3000);
            passengerDropdown(driver);
            Thread.sleep(3000);
            staticDropdowns(driver);
            Thread.sleep(3000);
            autoSuggestiveDropdowns(driver);
            Thread.sleep(3000);
            handlingCheckBox(driver);
            // click on search
            driver.findElement(By.cssSelector("input[name='ctl00$mainContent$btn_FindFlights']")).click();


            Thread.sleep(3000);
            driver.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
