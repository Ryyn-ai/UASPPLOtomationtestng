package com.uas.testing.otomation.test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.uas.testing.otomation.pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import java.time.Duration;

public class DemoblazeAutomationTest {
    WebDriver driver;
    HomePage home;
    ProductPage product;
    CartPage cart;

    static ExtentReports extent;
    static ExtentTest test;

    @BeforeSuite
    public void setupReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter("target/UAS_Automation_Report.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @BeforeClass
    public void setupBrowser() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com/");

        home = new HomePage(driver);
        product = new ProductPage(driver);
        cart = new CartPage(driver);
    }

    // --- 1. TEST SIGN UP (Baru) ---
    @Test(priority = 1)
    public void testSignUpValid() throws InterruptedException {
        test = extent.createTest("TC01 - Sign Up Valid");
        // Bikin username unik pakai timestamp biar gak error "User already exist"
        String uniqueUser = "rayyan" + System.currentTimeMillis();
        home.performSignUp(uniqueUser, "pass123");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        Assert.assertEquals(alert.getText(), "Sign up successful.");
        alert.accept();
    }

    // --- 2. TEST LOGIN INVALID (Baru) ---
    @Test(priority = 2)
    public void testLoginInvalid() throws InterruptedException {
        test = extent.createTest("TC02 - Login Invalid Password");
        home.performLogin("rayyan_rks_01", "salahpassword"); // Pass salah

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        Assert.assertEquals(alert.getText(), "Wrong password.");
        alert.accept();
        driver.navigate().refresh(); // Refresh biar bersih
    }

    // --- 3. TEST LOGIN VALID ---
    @Test(priority = 3)
    public void testLoginValid() throws InterruptedException {
        test = extent.createTest("TC03 - Login Valid");
        Thread.sleep(1000);
        home.performLogin("rayyan_rks_01", "rks2025"); // Pake akun asli
        Thread.sleep(3000);
        Assert.assertTrue(home.isWelcomeTextVisible(), "Login Gagal!");
    }

    // --- 4. TEST FILTER MONITOR ---
    @Test(priority = 4)
    public void testFilterMonitor() throws InterruptedException {
        test = extent.createTest("TC04 - Filter Kategori Monitor");
        Thread.sleep(2000);
        home.filterCategoryMonitor();
        Thread.sleep(2000);
        home.clickAppleMonitor();
    }

    // --- 5. TEST ADD TO CART ---
    @Test(priority = 5)
    public void testAddToCart() {
        test = extent.createTest("TC05 - Add Monitor to Cart");
        product.clickAddToCart();
        String alertMsg = product.handleAlertAndGetText();
        Assert.assertEquals(alertMsg, "Product added.");
    }

    // --- 6. TEST VERIFY CART (Baru) ---
    @Test(priority = 6)
    public void testVerifyCartContent() throws InterruptedException {
        test = extent.createTest("TC06 - Verify Cart Content");
        product.navigateToCart();
        Thread.sleep(2000);
        String itemName = cart.getFirstItemName();
        Assert.assertTrue(itemName.contains("Apple monitor"), "Barang di cart salah!");
    }

    // --- 7. TEST OPEN MODAL (Baru) ---
    @Test(priority = 7)
    public void testOpenCheckoutModal() throws InterruptedException {
        test = extent.createTest("TC07 - Open Checkout Modal");
        cart.clickPlaceOrder();
        Thread.sleep(1000);
        Assert.assertTrue(cart.isModalOpen(), "Modal tidak muncul!");
    }

    // --- 8. TEST CHECKOUT INVALID (Baru) ---
    @Test(priority = 8)
    public void testCheckoutInvalid() {
        test = extent.createTest("TC08 - Checkout Empty Fields");
        // Klik purchase tanpa isi nama/kartu
        cart.clickPurchase();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        Assert.assertEquals(alert.getText(), "Please fill out Name and Creditcard.");
        alert.accept();
    }

    // --- 9. TEST CHECKOUT VALID ---
    @Test(priority = 9)
    public void testCheckoutValid() throws InterruptedException {
        test = extent.createTest("TC09 - Checkout Valid");
        // Isi form sekarang
        cart.fillCheckoutForm("Rayyan Rabbani", "1234567890");
        cart.clickPurchase();

        Assert.assertTrue(cart.isTransactionSuccess(), "Transaksi Gagal");
        cart.closeConfirmation();
    }

    /// --- 10. TEST LOGOUT (PENUTUP) ---
    @Test(priority = 10)
    public void testLogout() throws InterruptedException {
        test = extent.createTest("TC10 - Logout System");

        // --- FIX UTAMA: Refresh halaman dulu ---
        driver.navigate().refresh();

        Thread.sleep(3000); // Tunggu refresh selesai & halaman stabil

        home.performLogout();

        Thread.sleep(2000); // Tunggu proses logout

        // Validasi
        Assert.assertTrue(home.isLogoutSuccess(), "Logout Gagal! Tombol Login tidak muncul.");
    }

    @AfterMethod
    public void logResult(ITestResult result) {
        if(result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test GAGAL: " + result.getThrowable());
        } else if(result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test BERHASIL");
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
        extent.flush();
    }
}