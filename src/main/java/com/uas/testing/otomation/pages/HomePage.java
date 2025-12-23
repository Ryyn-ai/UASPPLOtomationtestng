package com.uas.testing.otomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    // --- Locators ---
    By signUpMenu = By.id("signin2");
    By signUserField = By.id("sign-username");
    By signPassField = By.id("sign-password");
    By signUpBtn = By.xpath("//button[text()='Sign up']");

    By loginMenu = By.id("login2");
    By usernameField = By.id("loginusername");
    By passwordField = By.id("loginpassword");
    By loginButton = By.xpath("//button[@onclick='logIn()']");
    By nameDisplay = By.id("nameofuser");

    By monitorCategory = By.linkText("Monitors");
    By firstMonitorProduct = By.xpath("//a[contains(text(),'Apple monitor 24')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Actions ---

    // Fitur Sign Up
    public void performSignUp(String user, String pass) {
        driver.findElement(signUpMenu).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(signUserField)).sendKeys(user);
        driver.findElement(signPassField).sendKeys(pass);
        driver.findElement(signUpBtn).click();
    }

    // Fitur Login
    public void performLogin(String user, String pass) {
        driver.findElement(loginMenu).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).clear();
        driver.findElement(usernameField).sendKeys(user);
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(pass);
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public boolean isWelcomeTextVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(nameDisplay)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void filterCategoryMonitor() {
        wait.until(ExpectedConditions.elementToBeClickable(monitorCategory)).click();
    }

    public void clickAppleMonitor() {
        wait.until(ExpectedConditions.elementToBeClickable(firstMonitorProduct)).click();
    }
    // Locator Logout
    By logoutMenu = By.id("logout2");

    public void performLogout() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutMenu)).click();
    }

    public boolean isLogoutSuccess() {
        // Cek apakah tombol Login muncul kembali (artinya sudah logout)
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginMenu)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}