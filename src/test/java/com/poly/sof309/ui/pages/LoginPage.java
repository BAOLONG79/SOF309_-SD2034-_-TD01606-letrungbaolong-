package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * =========================================================================
 * [Y4] PAGE OBJECT MODEL (POM) CHO TRANG ĐĂNG NHẬP COFFEEPOLY
 * Locator được ánh xạ khớp với src/main/webapp/login.jsp
 * =========================================================================
 */
public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // 1. Định nghĩa các Locator khớp với login.jsp
    private final By txtEmail = By.name("email");
    private final By txtPassword = By.name("password");
    private final By btnLogin = By.cssSelector("form button.btn");
    private final By lblErrorMessage = By.cssSelector(".error");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    // 2. Các hành động nghiệp vụ
    public void enterUsername(String email) {
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(txtEmail));
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    public void enterPassword(String password) {
        WebElement passInput = wait.until(ExpectedConditions.visibilityOfElementLocated(txtPassword));
        passInput.clear();
        passInput.sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(btnLogin)).click();
    }

    public void login(String email, String password) {
        enterUsername(email);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lblErrorMessage)).getText();
    }
}

