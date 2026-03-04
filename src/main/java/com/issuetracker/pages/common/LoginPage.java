package com.issuetracker.pages.common;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By usernameField = By.id("customerEmailOrUsername");
    private By passwordField = By.cssSelector("input[type='password']");
    private By loginBtn = By.cssSelector("button.green-btn");
    private By logo = By.xpath("//div[contains(@class,'logo')]//img");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void login(String username, String password) {
        // Check if already logged in by looking for a dashboard element
        try {
            if (driver.findElements(By.cssSelector("h1.sub-title")).size() > 0) {
                return; // Already logged in
            }
        } catch (Exception e) {}

        WebElement userElem = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        userElem.clear();
        userElem.sendKeys(username);

        WebElement passElem = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        passElem.clear();
        passElem.sendKeys(password);
        
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
        
        // Wait for dashboard to load
        wait.until(ExpectedConditions.urlContains("/issue"));
    }

    public boolean isLogoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logo)).isDisplayed();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
