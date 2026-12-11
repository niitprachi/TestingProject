package testMe;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class checkboxClick {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
//        driver.findElement(By.xpath("//input[@id='monday']")).click();
        List<WebElement> checkbox = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        /* select all checkbox */

        for (WebElement checkboxClick : checkbox) {
            checkboxClick.click();
            if (checkboxClick.isSelected()==true) {
                String idValue = checkboxClick.getAttribute("id");
//               // Dynamically get the Xpath //
                WebElement labelText = driver.findElement(By.xpath("//label[@for='" +idValue +"']"));
                System.out.println(labelText.getText());
            }
        }
//                    OR
//        for (int i = 0; i<checkbox.size();i++) {
//            checkbox.get(i).click();
//        System.out.println("Text:" + checkbox.get(i).getText());
//        }

        /* click last 3 checkbox */
//        for (int i = 4; i<checkbox.size();i++) {
//            checkbox.get(i).click();
//        }

        /* click first 3 checkbox */

//        for (int i = 0; i<3;i++) {
//            checkbox.get(i).click();
//        }
//        Thread.sleep(2000);

//        for (int i = 0; i<3;i++) {
//            if (checkbox.
//            get(i).isSelected()) {
//                checkbox.get(i).click();
//
//            }
//        }

    }
}

