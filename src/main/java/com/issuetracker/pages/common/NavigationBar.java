package com.issuetracker.pages.common;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NavigationBar {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By menuToggle = By.cssSelector(".menu"); 
    private By userProfile = By.cssSelector(".user-profile");
    private By signOutBtn = By.xpath("//div[contains(text(),'Sign out')]");

    // Management Menus
    private By managementHeader = By.xpath("//span[text()='Management']/parent::a");
    private By projectsLink = By.xpath("//a[text()='Projects']");
    private By usersLink = By.xpath("//a[text()='Users']");
    private By clientsLink = By.xpath("//a[text()='Clients']");
    private By notificationsLink = By.xpath("//a[text()='Notifications']");
    private By homeLink = By.xpath("//span[text()='Home']/parent::a");
    private By reportTicketHomeBtn = By.cssSelector("a.report-btn[href='/issue/create']");

    public NavigationBar(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(menuToggle)).click();
    }

    public void expandManagement() {
        clickMenu();
        // Wait for management header to be clickable
        WebElement mgmt = wait.until(ExpectedConditions.elementToBeClickable(managementHeader));
        
        // Attempt to find usersLink without waiting too long to check visibility
        boolean isExpanded = false;
        try {
            WebElement ul = driver.findElement(usersLink);
            if (ul.isDisplayed()) isExpanded = true;
        } catch (Exception e) {}
        
        if (!isExpanded) {
            mgmt.click();
            // Small wait for transition
            try { Thread.sleep(500); } catch (InterruptedException e) {}
        }
    }

    public void goToProjects() {
        clickMenu();
        wait.until(ExpectedConditions.elementToBeClickable(managementHeader)).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(.,'Projects')]"))).click();
    }

    public void goToUsers() {
        clickMenu();
        wait.until(ExpectedConditions.elementToBeClickable(managementHeader)).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(.,'Users')]"))).click();
    }

    public void goToClients() {
        expandManagement();
        wait.until(ExpectedConditions.elementToBeClickable(clientsLink)).click();
    }

    public boolean isModuleVisible(String moduleName) {
        clickMenu();
        try {
            By locator = By.xpath("//a[contains(@href,'" + moduleName.toLowerCase() + "')]");
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickReportTicketFromHome() {
        wait.until(ExpectedConditions.elementToBeClickable(homeLink)).click();
        wait.until(ExpectedConditions.elementToBeClickable(reportTicketHomeBtn)).click();
    }

    public void logout() {
        // Sign out is usually inside the user profile dropdown or side menu
        clickMenu();
        wait.until(ExpectedConditions.elementToBeClickable(signOutBtn)).click();
    }
}
