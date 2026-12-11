package testMe;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.awt.*;
import java.time.Duration;
import java.util.List;

public class selectDropdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        WebElement drpdown =  driver.findElement(By.xpath("//select[@id='country']"));

        Select drpcountry = new Select(drpdown);
        drpcountry.selectByValue("germany");
//        drpcountry.selectByVisibleText("Canada");
//        drpcountry.selectByIndex(2);
        System.out.println("Selected country: " + drpcountry.getFirstSelectedOption().getText());

        List<WebElement> option = drpcountry.getOptions();
        System.out.println("Size:" + option.size());

        for(WebElement options : option) {
            System.out.println("country option" + options.getText());

        }

    }
}
