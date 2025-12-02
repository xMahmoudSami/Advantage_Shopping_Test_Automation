package Test_Cases;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class Test_Suit {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://www.advantageonlineshopping.com/#/");
    }

    @Test(priority = 1)
    public void TC01() throws InterruptedException {
        Thread.sleep(9000);
        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("a.create-new-account")).click();
        Thread.sleep(5000);

        String username = "User" + (System.currentTimeMillis() % 10000000);
        driver.findElement(By.name("usernameRegisterPage")).sendKeys(username);
        driver.findElement(By.name("emailRegisterPage")).sendKeys(username + "@test.com");
        driver.findElement(By.name("passwordRegisterPage")).sendKeys("Aa123456");
        driver.findElement(By.name("confirm_passwordRegisterPage")).sendKeys("Aa123456");

        driver.findElement(By.name("first_nameRegisterPage")).sendKeys("Mahmoud");
        driver.findElement(By.name("last_nameRegisterPage")).sendKeys("Test");
        driver.findElement(By.name("phone_numberRegisterPage")).sendKeys("0123456789");

        new Select(driver.findElement(By.name("countryListboxRegisterPage"))).selectByVisibleText("United States");
        driver.findElement(By.name("cityRegisterPage")).sendKeys("New York");
        driver.findElement(By.name("addressRegisterPage")).sendKeys("5th Avenue");
        driver.findElement(By.name("state_/_province_/_regionRegisterPage")).sendKeys("NY");
        driver.findElement(By.name("postal_codeRegisterPage")).sendKeys("10001");

        Thread.sleep(2000);
        driver.findElement(By.name("i_agree")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("register_btn")).click();

        Thread.sleep(8000);
        driver.findElement(By.className("logoDemo")).click();
        Thread.sleep(8000);

        driver.findElement(By.id("speakersImg")).click();
        Thread.sleep(8000);
        driver.findElement(By.id("20")).click();
        Thread.sleep(5000);
        driver.findElement(By.name("save_to_cart")).click();
        Thread.sleep(5000);

        driver.findElement(By.id("menuCart")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("checkOutButton")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("next_btn")).click();
        Thread.sleep(5000);

        driver.findElement(By.name("safepay_username")).sendKeys("SafeUser");
        driver.findElement(By.name("safepay_password")).sendKeys("SafePass123");
        Thread.sleep(2000);
        driver.findElement(By.id("pay_now_btn_SAFEPAY")).click();
        Thread.sleep(5000);

        Assert.assertTrue(driver.getPageSource().contains("Thank you for buying"));
    }

    @Test(priority = 2)
    public void TC02() throws InterruptedException {
        Thread.sleep(9000);
        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("a.create-new-account")).click();
        Thread.sleep(5000);

        String username = "User" + (System.currentTimeMillis() % 10000000);
        driver.findElement(By.name("usernameRegisterPage")).sendKeys(username);
        driver.findElement(By.name("emailRegisterPage")).sendKeys(username + "@test.com");
        driver.findElement(By.name("passwordRegisterPage")).sendKeys("Aa123456");
        driver.findElement(By.name("confirm_passwordRegisterPage")).sendKeys("Aa123456");

        Thread.sleep(2000);
        driver.findElement(By.name("i_agree")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("register_btn")).click();

        Thread.sleep(8000);
        driver.findElement(By.className("logoDemo")).click();
        Thread.sleep(8000);

        driver.findElement(By.id("miceImg")).click();
        Thread.sleep(8000);
        driver.findElement(By.id("27")).click();
        Thread.sleep(5000);
        driver.findElement(By.name("save_to_cart")).click();
        Thread.sleep(5000);

        driver.findElement(By.id("menuCart")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("checkOutButton")).click();
        Thread.sleep(5000);

        driver.findElement(By.id("next_btn")).click();
        Thread.sleep(3000);

        Assert.assertTrue(driver.findElement(By.id("shippingDetails")).isDisplayed());
    }

    @Test(priority = 3)
    public void TC03() throws InterruptedException {
        Thread.sleep(9000);
        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("a.create-new-account")).click();
        Thread.sleep(5000);

        String username = "User" + (System.currentTimeMillis() % 10000000);
        driver.findElement(By.name("usernameRegisterPage")).sendKeys(username);
        driver.findElement(By.name("emailRegisterPage")).sendKeys(username + "@test.com");
        driver.findElement(By.name("passwordRegisterPage")).sendKeys("Aa123456");
        driver.findElement(By.name("confirm_passwordRegisterPage")).sendKeys("Aa123456");

        driver.findElement(By.name("first_nameRegisterPage")).sendKeys("Mahmoud");
        driver.findElement(By.name("last_nameRegisterPage")).sendKeys("Test");

        new Select(driver.findElement(By.name("countryListboxRegisterPage"))).selectByVisibleText("United States");
        driver.findElement(By.name("cityRegisterPage")).sendKeys("New York");
        driver.findElement(By.name("addressRegisterPage")).sendKeys("5th Avenue");
        driver.findElement(By.name("state_/_province_/_regionRegisterPage")).sendKeys("NY");
        driver.findElement(By.name("postal_codeRegisterPage")).sendKeys("10001");

        Thread.sleep(2000);
        driver.findElement(By.name("i_agree")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("register_btn")).click();

        Thread.sleep(8000);
        driver.findElement(By.className("logoDemo")).click();
        Thread.sleep(8000);

        driver.findElement(By.id("laptopsImg")).click();
        Thread.sleep(8000);
        driver.findElement(By.id("10")).click();
        Thread.sleep(5000);
        driver.findElement(By.name("save_to_cart")).click();
        Thread.sleep(5000);

        driver.findElement(By.id("menuCart")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("checkOutButton")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("next_btn")).click();
        Thread.sleep(5000);

        driver.findElement(By.name("safepay_username")).sendKeys("SafeUser");
        driver.findElement(By.name("safepay_password")).sendKeys("SafePass123");
        Thread.sleep(2000);
        driver.findElement(By.id("pay_now_btn_SAFEPAY")).click();
        Thread.sleep(5000);

        Assert.assertTrue(driver.getPageSource().contains("Thank you for buying"));
    }

    @Test(priority = 4)
    public void TC04() throws InterruptedException {
        Thread.sleep(9000);
        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("a.create-new-account")).click();
        Thread.sleep(5000);

        String username = "User" + (System.currentTimeMillis() % 10000000);
        driver.findElement(By.name("usernameRegisterPage")).sendKeys(username);
        driver.findElement(By.name("emailRegisterPage")).sendKeys(username + "@test.com");
        driver.findElement(By.name("passwordRegisterPage")).sendKeys("Aa123456");
        driver.findElement(By.name("confirm_passwordRegisterPage")).sendKeys("Aa123456");

        driver.findElement(By.name("first_nameRegisterPage")).sendKeys("Mahmoud");
        driver.findElement(By.name("last_nameRegisterPage")).sendKeys("Test");
        driver.findElement(By.name("phone_numberRegisterPage")).sendKeys("0123456789");

        Thread.sleep(2000);
        driver.findElement(By.name("i_agree")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("register_btn")).click();

        Thread.sleep(8000);
        driver.findElement(By.className("logoDemo")).click();
        Thread.sleep(8000);

        driver.findElement(By.id("headphonesImg")).click();
        Thread.sleep(8000);
        driver.findElement(By.id("15")).click();
        Thread.sleep(5000);
        driver.findElement(By.name("save_to_cart")).click();
        Thread.sleep(5000);

        driver.findElement(By.id("menuCart")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("checkOutButton")).click();
        Thread.sleep(5000);

        driver.findElement(By.id("next_btn")).click();
        Thread.sleep(3000);

        Assert.assertTrue(driver.findElement(By.id("shippingDetails")).isDisplayed());
    }

    @Test(priority = 5)
    public void TC05() throws InterruptedException {
        Thread.sleep(9000);
        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("a.create-new-account")).click();
        Thread.sleep(5000);

        String username = "User" + (System.currentTimeMillis() % 10000000);
        driver.findElement(By.name("usernameRegisterPage")).sendKeys(username);

        driver.findElement(By.name("emailRegisterPage")).click();
        driver.findElement(By.name("emailRegisterPage")).sendKeys(Keys.TAB);

        driver.findElement(By.name("passwordRegisterPage")).sendKeys("Aa123456");
        driver.findElement(By.name("confirm_passwordRegisterPage")).sendKeys("Aa123456");

        Thread.sleep(2000);
        driver.findElement(By.name("i_agree")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("register_btn")).click();
        Thread.sleep(2000);

        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[contains(text(), 'Email field is required')]")));
        Assert.assertTrue(errorMsg.isDisplayed());
    }

    @Test(priority = 6)
    public void TC06() throws InterruptedException {
        Thread.sleep(9000);
        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("a.create-new-account")).click();
        Thread.sleep(5000);

        driver.findElement(By.name("usernameRegisterPage")).click();
        driver.findElement(By.name("usernameRegisterPage")).sendKeys(Keys.TAB);

        driver.findElement(By.name("emailRegisterPage")).sendKeys("test@test.com");
        driver.findElement(By.name("passwordRegisterPage")).sendKeys("Aa123456");
        driver.findElement(By.name("confirm_passwordRegisterPage")).sendKeys("Aa123456");

        Thread.sleep(2000);
        driver.findElement(By.name("i_agree")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("register_btn")).click();
        Thread.sleep(2000);

        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[contains(text(), 'Registration failed. Please try again.')]")));
        Assert.assertTrue(errorMsg.isDisplayed());
    }

    @Test(priority = 7)
    public void TC07() throws InterruptedException {
        Thread.sleep(9000);
        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("a.create-new-account")).click();
        Thread.sleep(5000);

        String username = "User" + (System.currentTimeMillis() % 10000000);
        driver.findElement(By.name("usernameRegisterPage")).sendKeys(username);
        driver.findElement(By.name("emailRegisterPage")).sendKeys(username + "@test.com");

        driver.findElement(By.name("passwordRegisterPage")).click();
        driver.findElement(By.name("passwordRegisterPage")).sendKeys(Keys.TAB);

        driver.findElement(By.name("confirm_passwordRegisterPage")).click();
        driver.findElement(By.name("confirm_passwordRegisterPage")).sendKeys(Keys.TAB);

        Thread.sleep(2000);
        driver.findElement(By.name("i_agree")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("register_btn")).click();
        Thread.sleep(2000);

        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[contains(text(), 'Password field is required')]")));
        Assert.assertTrue(errorMsg.isDisplayed());
    }

    @Test(priority = 8)
    public void TC08() throws InterruptedException {
        Thread.sleep(9000);
        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("a.create-new-account")).click();
        Thread.sleep(5000);

        String username = "User" + (System.currentTimeMillis() % 10000000);
        driver.findElement(By.name("usernameRegisterPage")).sendKeys(username);
        driver.findElement(By.name("emailRegisterPage")).sendKeys(username + "@test.com");
        driver.findElement(By.name("passwordRegisterPage")).sendKeys("Aa123456");
        driver.findElement(By.name("confirm_passwordRegisterPage")).sendKeys("Bb123456");

        Thread.sleep(2000);
        driver.findElement(By.name("i_agree")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("register_btn")).click();
        Thread.sleep(2000);

        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[contains(text(), 'Passwords do not match')]")));
        Assert.assertTrue(errorMsg.isDisplayed());
    }

    @Test(priority = 9)
    public void TC09() throws InterruptedException {
        Thread.sleep(9000);
        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("a.create-new-account")).click();
        Thread.sleep(5000);

        String username = "User" + (System.currentTimeMillis() % 10000000);
        driver.findElement(By.name("usernameRegisterPage")).sendKeys(username);
        driver.findElement(By.name("emailRegisterPage")).sendKeys(username + "@test.com");
        driver.findElement(By.name("passwordRegisterPage")).sendKeys("Aa123456");
        driver.findElement(By.name("confirm_passwordRegisterPage")).sendKeys("Aa123456");

        Thread.sleep(2000);
        driver.findElement(By.name("i_agree")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("register_btn")).click();
        Thread.sleep(8000);

        driver.findElement(By.id("menuUserLink")).click();
        Thread.sleep(3000);

        WebElement signOutBtn = driver.findElement(By.xpath("//label[contains(text(), 'Sign out')]"));
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", signOutBtn);

        Thread.sleep(5000);

        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(3000);
        driver.findElement(By.name("username")).sendKeys("WrongUser" + username);
        driver.findElement(By.name("password")).sendKeys("Aa123456");
        driver.findElement(By.id("sign_in_btn")).click();
        Thread.sleep(3000);

        Assert.assertTrue(driver.findElement(By.id("signInResultMessage")).isDisplayed());
    }

    @Test(priority = 10)
    public void TC10() throws InterruptedException {
        Thread.sleep(9000);
        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("a.create-new-account")).click();
        Thread.sleep(5000);

        String username = "User" + (System.currentTimeMillis() % 10000000);
        driver.findElement(By.name("usernameRegisterPage")).sendKeys(username);
        driver.findElement(By.name("emailRegisterPage")).sendKeys(username + "@test.com");
        driver.findElement(By.name("passwordRegisterPage")).sendKeys("Aa123456");
        driver.findElement(By.name("confirm_passwordRegisterPage")).sendKeys("Aa123456");

        Thread.sleep(2000);
        driver.findElement(By.name("i_agree")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("register_btn")).click();
        Thread.sleep(8000);

        driver.findElement(By.id("menuUserLink")).click();
        Thread.sleep(3000);

        WebElement signOutBtn = driver.findElement(By.xpath("//label[contains(text(), 'Sign out')]"));
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", signOutBtn);

        Thread.sleep(5000);

        driver.findElement(By.id("menuUser")).click();
        Thread.sleep(3000);
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys("WrongPass123");
        driver.findElement(By.id("sign_in_btn")).click();
        Thread.sleep(3000);

        Assert.assertTrue(driver.findElement(By.id("signInResultMessage")).isDisplayed());
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}