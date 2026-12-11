package testMe;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class switchtoWindow {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();

        Set<String> windowHandle = driver.getWindowHandles();
//        List<String> windowListhandle = new ArrayList(windowHandle);

        System.out.println("Current Window Handle: " + windowHandle);

//        String parentHandle = windowListhandle.get(0);
//        String childHandle = windowListhandle.get(1);
//
//        driver.switchTo().window(childHandle);
//        System.out.println("Child Title: " + driver.getTitle());
//
//        driver.switchTo().window(parentHandle);
//        System.out.println("Parent Title: " + driver.getTitle());

//--------  Particular browser window URl-------//
//        for (String handle : windowHandle){
//            String title = driver.switchTo().window(handle).getTitle();
//
//            if (title.equals("OrangeHRM")){
//                System.out.println(driver.getCurrentUrl());
//            }
//        }

//-----------Get the particular window browser get close------------//

        for(String closeHandle : windowHandle){
            String closeTitle = driver.switchTo().window(closeHandle).getTitle();
            System.out.println("titles are: " +  closeTitle);

            if(closeTitle.equals("Human Resources Management Software | HRMS | OrangeHRM")){
                driver.close();

            }
        }


    }
}
