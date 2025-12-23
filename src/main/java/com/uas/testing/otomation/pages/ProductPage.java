package com.uas.testing.otomation.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage {
    WebDriver driver;
    WebDriverWait wait;

    // --- Locators ---
    By addToCartBtn = By.xpath("//a[text()='Add to cart']");
    By cartMenuLink = By.id("cartur");

    // --- Constructor ---
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Actions ---
    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
    }

    public String handleAlertAndGetText() {
        // Menunggu alert muncul, mengambil teks, dan menutupnya (Accept)
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();
        return alertText;
    }

    public void navigateToCart() {
        driver.findElement(cartMenuLink).click();
    }
}