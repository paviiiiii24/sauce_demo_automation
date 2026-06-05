package TaskSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LockedUserTest {

    public static void main(String[] args) throws InterruptedException {

       

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        // Login with locked user
        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        // Error message
        String error = driver.findElement(By.xpath("//h3[@data-test='error']")).getText();

        System.out.println(error);

        Thread.sleep(3000);

        driver.quit();
    }
}