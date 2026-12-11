package testMe;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class dynamicPagination {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.opencart.com/index.php?route=cms/demo");
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

        driver.findElement(By.xpath("//input[@id='input-username']")).sendKeys("demo");
        driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("demo");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        driver.findElement(By.xpath("//a[@class='parent collapsed'][normalise-space()='Customers']")).click();
        driver.findElement(By.xpath("//ul[@id='collapse-5']//a[contains(text(),'Customers')]")).click();

        /* String s = "showing 1 t0 10 of 19081(1909 Pages)"
          s.SubString(26,30)    ... but we want dynamically no. of total pages
          s.Substring(s.indexOf("(")+1, s.indexOf("Pages")-1)
         */

       String text = driver.findElement(By.xpath("//div[contains(text(), 'Pages')]")).getText();
        int total_Pages= Integer.parseInt(text.substring(text.indexOf("(")+1, text.indexOf("Pages")-1));

        //Repeating pagination we use Loop
        for(int p = 1; p<= total_Pages; p++)
        {
            if(p>1)
            {
               WebElement active_page =  driver.findElement(By.xpath("//ul[@class='pagination']//*[text()='+ p +']"));
               active_page.click();


            }
            // Reading the data from the table
            int no_Rows = driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr")).getSize();
            for (int r = 1; r <= no_Rows; r++) {
                String cust_Name = driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+r+"]/td[2]")).getText();
                String email = driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+r+"]/td[3]")).getText();

                System.out.println(cust_Name+"\t" +email+"\t");
            }

        }

    }
}
