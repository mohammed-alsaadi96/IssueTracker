package com.issuetracker.pages.manage_archive;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ManageArchivePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By archiveTable = By.id("archiveTable");
    private By restoreBtn = By.xpath("//button[contains(text(),'Restore')]");
    private By searchField = By.cssSelector("input[type='search']");

    public ManageArchivePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void restoreTicket(String ticketId) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchField)).sendKeys(ticketId);
        wait.until(ExpectedConditions.elementToBeClickable(restoreBtn)).click();
    }

    public boolean isTicketInTable(String ticketId) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchField)).sendKeys(ticketId);
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='archiveTable']//tbody//tr"));
        return rows.size() > 0 && rows.get(0).getText().contains(ticketId);
    }
}
