
package TaskSelenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ValidCheckoutTest {

	public static void main(String[] args) throws InterruptedException {

		// Chrome Options
		ChromeOptions options = new ChromeOptions();

		options.addArguments("--incognito");
		options.addArguments("--disable-notifications");
		options.addArguments("--disable-save-password-bubble");

		// Launch Browser
		WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Open Website
		driver.get("https://www.saucedemo.com/");
        
		// Login
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

		// Add Products
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();

		// Open Cart
		driver.findElement(By.className("shopping_cart_link")).click();

		// Verify Products
		List<WebElement> products = driver.findElements(By.className("inventory_item_name"));
        for (WebElement product : products) {
        	System.out.println(product.getText());
		}

		// Checkout
		driver.findElement(By.id("checkout")).click();

		// Enter Details
		driver.findElement(By.id("first-name")).sendKeys("Pavi");
		driver.findElement(By.id("last-name")).sendKeys("Tester");
		driver.findElement(By.id("postal-code")).sendKeys("600001");

		// Continue
		driver.findElement(By.id("continue")).click();

		// Explicit Wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));

		// Finish Order
		driver.findElement(By.id("finish")).click();

		// Success Message
		String successMsg = driver.findElement(By.className("complete-header")).getText();
        System.out.println(successMsg);

		Thread.sleep(3000);
        driver.quit();
	}
}

