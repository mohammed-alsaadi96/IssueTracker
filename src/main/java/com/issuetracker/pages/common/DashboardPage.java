package com.issuetracker.pages.common;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By welcomeMsg = By.cssSelector("h1.sub-title");
    private By reportTicketBtn = By.cssSelector("a.report-btn");
    private By requiresActionTable = By.cssSelector(".p-datatable-table"); 
    private By allTicketsTable = By.xpath("(//table[contains(@class,'p-datatable-table')])[2]");
    private By searchIcon = By.cssSelector(".fa-search");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isWelcomeMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeMsg)).isDisplayed();
    }

    public void clickReportTicket() {
        wait.until(ExpectedConditions.elementToBeClickable(reportTicketBtn)).click();
    }

    public boolean isRequiresActionTableDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(requiresActionTable)).isDisplayed();
    }

    public boolean isAllTicketsTableDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(allTicketsTable)).isDisplayed();
    }
}
