package testMe;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class testBrowser {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.youtube.com/");
        Thread.sleep(6000);
        driver.navigate().to("https://the-internet.herokuapp.com/");
//        driver.navigate().back();
//        driver.findElement(By.linkText("Form Authentication")).click();
        driver.findElement(By.partialLinkText("Form")).click();
//        driver.findElement(By.name("username")).sendKeys("tomsmith");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.xpath("//input[@id='username']")).sendKeys("tomsmith");
        driver.findElement(By.cssSelector("input#password")).sendKeys("SuperSecretPassword!");
//        driver.findElement(By.className("radius")).click();
//        driver.findElement(By.cssSelector("button.radius")).click();
        driver.findElement(By.tagName("button")).click();
        Thread.sleep(4000);
//        driver.navigate().wait(5000);
        driver.navigate().to("https://www.google.com/");
        String googleTitle = driver.getTitle();
        System.out.println("Title is  " +  googleTitle );
        Thread.sleep(4000);
//        String googlePageSource = driver.getPageSource();
//        System.out.println("Page Source is" +  googlePageSource);
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current Url is  " +  currentUrl);
        String googleHandle = driver.getWindowHandle();
        System.out.println("Handle is  " +  googleHandle);
//        driver.findElements(By.tagName("a")).get(0).click();

        driver.quit(); //  close all open windows browser
//        driver.close(); // close only that window browser


    }
}
