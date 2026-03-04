package com.issuetracker.pages.manage_notification;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ManageNotificationPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By addNotificationBtn = By.xpath("//button[contains(text(),'New Notification')]");
    private By searchField = By.cssSelector("input[type='search']");
    private By notificationTable = By.id("notificationTable");
    
    // Add Notification Form
    private By subjectField = By.id("Subject");
    private By messageField = By.id("Message");
    private By submitBtn = By.cssSelector("button[type='submit']");

    public ManageNotificationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickNewNotification() {
        wait.until(ExpectedConditions.elementToBeClickable(addNotificationBtn)).click();
    }

    public void createNotification(String subject, String message) {
        clickNewNotification();
        wait.until(ExpectedConditions.visibilityOfElementLocated(subjectField)).sendKeys(subject);
        driver.findElement(messageField).sendKeys(message);
        driver.findElement(submitBtn).click();
    }

    public boolean isNotificationInTable(String subject) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchField)).sendKeys(subject);
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='notificationTable']//tbody//tr"));
        return rows.size() > 0 && rows.get(0).getText().contains(subject);
    }
}
