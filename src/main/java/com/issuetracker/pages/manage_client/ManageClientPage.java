package com.issuetracker.pages.manage_client;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ManageClientPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By newClientBtn = By.cssSelector("button.new-btn");
    private By searchField = By.cssSelector("input[placeholder='Search']");
    private By clientTable = By.cssSelector(".p-datatable-table");
    
    // Client Form (Assuming common fields for dynamic discovery)
    private By clientNameField = By.id("clientName");
    private By submitBtn = By.cssSelector("button[type='submit']");

    public ManageClientPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickNewClient() {
        wait.until(ExpectedConditions.elementToBeClickable(newClientBtn)).click();
    }

    public void searchClient(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchField)).sendKeys(name);
    }

    public boolean isClientInTable(String clientName) {
        searchClient(clientName);
        List<WebElement> rows = driver.findElements(By.xpath("//table//tbody//tr"));
        return rows.size() > 0 && rows.get(0).getText().contains(clientName);
    }

    public void deleteClient(String clientName) {
        // Implementation for deleting client if delete icon is stable
    }
}
