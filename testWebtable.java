package testMe;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.Arrays;

public class testWebtable {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://blazedemo.com/");

        WebElement departCity = driver.findElement(By.xpath("//select[@name='fromPort' and @class='form-inline']"));

        Select options = new Select(departCity);
        options.selectByValue("Boston");

        WebElement destinationCity = driver.findElement(By.xpath("//select[@name='toPort' and @class='form-inline']"));
        Select optionsd = new Select(destinationCity);
        optionsd.selectByVisibleText("London");

        driver.findElement(By.xpath("//input[@type='submit' and @value='Find Flights']")).click();

        int rows = driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size();
        System.out.println("Number of rows: " + rows);
        int cols = driver.findElements(By.xpath("//table[@class='table']//th")).size();
        System.out.println("Number of columns: " + cols);

        double[] priceArray = new double[rows];
        for (int r = 1; r <= rows; r++) {
            String price = driver.findElement(By.xpath("//table[@class='table']//tbody//tr[" + r + "]//td[6]")).getText();
            System.out.println(price);
            //row is staring from 1 if we take priceArray[r] its take r value[1], but in array index start from 0 so we take [r-1]
            //means loop go to 1st row calculation is Picearray[r-1] means 1-1=0, so index will start from 0
            priceArray[r - 1] = Double.parseDouble(price.replace("$", "").replace(",", "").trim());
        }
        System.out.println("Original price: " + Arrays.toString(priceArray));

        Arrays.sort(priceArray);
        System.out.println("Sorted price: " + Arrays.toString(priceArray));

        double lowestprice = priceArray[0];
        System.out.println("Lowest price: " + lowestprice);


// Loop for the lowest price flight button click
        for (int r = 1; r <= rows; r++) {
            String price = driver.findElement(By.xpath("//table[@class='table']//tbody//tr[" + r + "]//td[6]")).getText();
            System.out.println(price);

            double currentPrice = Double.parseDouble(price.replace("$", "").replace(",", "").trim());
            System.out.println("Current price: " + currentPrice);

            if (Double.compare(currentPrice, lowestprice) == 0) {
                driver.findElement(By.xpath("//table[@class='table']//tbody//tr[" + r + "]//td[1]//input[@type='submit']")).click();

                System.out.println("Lowest flight price is: " + lowestprice);
                break;
            }
        }
    }
}