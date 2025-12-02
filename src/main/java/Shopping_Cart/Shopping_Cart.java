package Shopping_Cart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

import java.util.HashMap;
import java.util.Map;

public class Shopping_Cart {

    WebDriver driver;

    @BeforeMethod
    public void setup() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<String, Object>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        driver.navigate().to("https://www.advantageonlineshopping.com/#/");
        Thread.sleep(8000);
    }

    @Test(priority = 1)
    public void TC01_AddToCart() throws InterruptedException {
        driver.findElement(By.id("speakersImg")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("20")).click();
        Thread.sleep(5000);
        driver.findElement(By.name("save_to_cart")).click();
        Thread.sleep(3000);
        System.out.println("TC01: Pass - Added to cart.");
    }

    @Test(priority = 2)
    public void TC02_OpenCartPage() throws InterruptedException {
        driver.findElement(By.id("speakersImg")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("20")).click();
        Thread.sleep(5000);
        driver.findElement(By.name("save_to_cart")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("menuCart")).click();
        Thread.sleep(5000);
        System.out.println("TC12: Pass - Cart opened.");
    }

    @Test(priority = 3)
    public void TC03_RemoveProduct() throws InterruptedException {
        driver.findElement(By.id("speakersImg")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("20")).click();
        Thread.sleep(5000);
        driver.findElement(By.name("save_to_cart")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("menuCart")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[contains(text(),'REMOVE')]")).click();
        Thread.sleep(3000);
        System.out.println("TC19: Pass - Product removed.");
    }

    @Test(priority = 4)
    public void TC04_AddMultipleItems() throws InterruptedException {
        driver.findElement(By.id("speakersImg")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("20")).click();
        Thread.sleep(5000);
        driver.findElement(By.name("save_to_cart")).click();
        Thread.sleep(3000);
        driver.navigate().to("https://www.advantageonlineshopping.com/#/");
        Thread.sleep(5000);
        driver.findElement(By.id("miceImg")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("28")).click();
        Thread.sleep(5000);
        driver.findElement(By.name("save_to_cart")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("menuCart")).click();
        Thread.sleep(5000);
        System.out.println("TC02: Pass - Multiple items added.");
    }

    @Test(priority = 5)
    public void TC05_VerifyQuantityIncrease() throws InterruptedException {
        driver.findElement(By.id("speakersImg")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("20")).click();
        Thread.sleep(5000);
        driver.findElement(By.className("plus")).click();
        Thread.sleep(2000);
        driver.findElement(By.name("save_to_cart")).click();
        Thread.sleep(3000);
        WebElement cartCount = driver.findElement(By.xpath("//span[contains(@class, 'cart') and contains(@class, 'ng-binding')]"));
        System.out.println("TC06: Pass - Quantity Count is: " + cartCount.getText());
    }

    @Test(priority = 6)
    public void TC06_VerifyTotal_Success() throws InterruptedException {
        System.out.println("--- Starting TC23 (With clear fields) ---");

        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(3000);
        driver.findElement(By.name("username")).sendKeys("Mahmoud");
        driver.findElement(By.name("password")).sendKeys("Mahmoud123@");
        driver.findElement(By.id("sign_in_btn")).click();
        Thread.sleep(5000);

        driver.findElement(By.id("speakersImg")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("20")).click();
        Thread.sleep(5000);
        driver.findElement(By.name("save_to_cart")).click();
        Thread.sleep(3000);

        driver.findElement(By.id("menuCart")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("checkOutButton")).click();
        Thread.sleep(5000);

        driver.findElement(By.id("next_btn")).click();
        Thread.sleep(5000);

        WebElement usernameField = driver.findElement(By.name("safepay_username"));
        usernameField.clear();
        usernameField.sendKeys("Mahmoud");

        WebElement passwordField = driver.findElement(By.name("safepay_password"));
        passwordField.clear();
        passwordField.sendKeys("Mahmoud123@");

        Thread.sleep(2000);

        driver.findElement(By.id("pay_now_btn_SAFEPAY")).click();
        Thread.sleep(5000);

        System.out.println("TC23: Passed - Payment processed with cleared fields.");
    }

    @Test(priority = 7)
    public void TC07_VerifyCartRetentionAfterLogout() throws InterruptedException {
        System.out.println("--- Starting TC24 (Cart Retention Test) ---");

        System.out.println("Step 1: Initial Login");
        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(3000);
        driver.findElement(By.name("username")).sendKeys("Mahmoud");
        driver.findElement(By.name("password")).sendKeys("Mahmoud123@");
        driver.findElement(By.id("sign_in_btn")).click();
        Thread.sleep(5000);

        System.out.println("Step 2: Adding Product");
        driver.findElement(By.id("speakersImg")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("20")).click();
        Thread.sleep(5000);
        driver.findElement(By.name("save_to_cart")).click();
        Thread.sleep(3000);

        System.out.println("Step 3: Signing Out");
        driver.findElement(By.id("menuUserLink")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//label[contains(text(), 'Sign out')]")).click();
        Thread.sleep(5000);

        System.out.println("Step 4: Logging In Again");
        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(3000);
        driver.findElement(By.name("username")).sendKeys("Mahmoud");
        driver.findElement(By.name("password")).sendKeys("Mahmoud123@");
        driver.findElement(By.id("sign_in_btn")).click();
        Thread.sleep(5000);

        System.out.println("Step 5: Checking Cart Content");
        driver.findElement(By.id("menuCart")).click();
        Thread.sleep(5000);

        try {
            WebElement productName = driver.findElement(By.xpath("//tr[@class='ng-scope']//h3"));

            throw new RuntimeException("Test FAILED: Bug Found! Cart retained items: " + productName.getText());

        } catch (org.openqa.selenium.NoSuchElementException e) {
            System.out.println("Test PASSED: Cart is empty.");
        }
    }

    @AfterMethod
    public void teardown(){
        if (driver != null){
            driver.quit();
        }
    }
}