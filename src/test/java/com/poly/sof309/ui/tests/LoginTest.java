package com.poly.sof309.ui.tests;

import com.poly.sof309.DriverManager;
import com.poly.sof309.ui.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * =========================================================================
 * [Y4 - Tuần 4] KỊCH BẢN TESTNG CHO SELENIUM UI & DATA-DRIVEN
 * =========================================================================
 */
public class LoginTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private final String BASE_URL = System.getProperty("baseUrl", "http://localhost:8080/CoffeePoly/login");

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        // Kiểm tra nếu chạy trên CI/CD GitHub Actions thì bật Headless
        if (Boolean.parseBoolean(System.getenv("CI"))) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        DriverManager.setDriver(driver);
        loginPage = new LoginPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            DriverManager.setDriver(null);
        }
    }

    @Test(groups = "smoke")
    public void testLoginSuccessUI() {
        driver.get(BASE_URL);
        loginPage.login("admin@coffeepoly.com", "Admin@123");
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/admin") || currentUrl.contains("/products"),
                "Sau khi đăng nhập thành công phải chuyển sang /admin hoặc /products, URL hiện tại: " + currentUrl);
    }

    // --- Cấu hình Data-Driven Testing với @DataProvider ---
    @DataProvider(name = "loginAccounts")
    public Object[][] getLoginData() {
        return new Object[][] {
            {"admin@coffeepoly.com", "Admin@123", true},      // Tài khoản admin đúng -> Thành công (/admin)
            {"admin@coffeepoly.com", "wrongPass", false},     // Sai mật khẩu -> Thất bại (/login)
            {"unknown@coffeepoly.com", "Admin@123", false}    // Tài khoản không tồn tại -> Thất bại (/login)
        };
    }

    @Test(dataProvider = "loginAccounts", groups = "smoke")
    public void testLoginDataDriven(String email, String pass, boolean isExpectedSuccess) {
        driver.get(BASE_URL);
        loginPage.login(email, pass);

        String currentUrl = driver.getCurrentUrl();
        if (isExpectedSuccess) {
            Assert.assertTrue(currentUrl.contains("/admin") || currentUrl.contains("/products"),
                    "Kỳ vọng đăng nhập thành công cho tài khoản: " + email + " (URL: " + currentUrl + ")");
        } else {
            Assert.assertTrue(currentUrl.contains("/login"),
                    "Kỳ vọng ở lại trang login khi đăng nhập thất bại với: " + email);
            Assert.assertFalse(loginPage.getErrorMessage().isBlank(),
                    "Phải hiển thị thông báo lỗi khi đăng nhập thất bại");
        }
    }
}