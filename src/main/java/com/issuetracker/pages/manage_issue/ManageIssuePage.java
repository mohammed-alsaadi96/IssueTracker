package com.issuetracker.pages.manage_issue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ManageIssuePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By reportTicketBtn = By.xpath("//button[contains(text(),'Report a New Ticket')]");
    private By ticketTable = By.id("allTicketsTable");
    private By searchField = By.cssSelector("input[type='search']");
    
    // Create Ticket Form (Wizard Steps)
    private By projectDropdownTrigger = By.cssSelector(".p-dropdown-trigger");
    private By ticketTitleField = By.id("ticketTitle");
    private By nextBtn = By.cssSelector("button.next-btn");
    private By previousBtn = By.cssSelector("button.previous-btn");
    
    // Step 2
    private By bugCategoryRadio = By.xpath("//label[contains(text(),'Bug')]");
    private By criticalSeverityRadio = By.xpath("//label[contains(text(),'Critical')]");
    
    // Step 3
    private By descriptionArea = By.id("description");
    private By expectedBehaviorArea = By.id("expectedBehavior");
    
    // Step 5
    private By additionalNotesArea = By.id("additionalNotes");

    public ManageIssuePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickReportTicket() {
        wait.until(ExpectedConditions.elementToBeClickable(reportTicketBtn)).click();
    }

    public void createTicketWizard(String title, String project, String category, String severity, String description) {
        // Step 1
        wait.until(ExpectedConditions.visibilityOfElementLocated(ticketTitleField)).sendKeys(title);
        // Note: Project selection requires more logic for dropdown clicking, following by item click
        driver.findElement(nextBtn).click();
        
        // Step 2
        wait.until(ExpectedConditions.elementToBeClickable(bugCategoryRadio)).click();
        driver.findElement(criticalSeverityRadio).click();
        driver.findElement(nextBtn).click();
        
        // Step 3
        wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionArea)).sendKeys(description);
        driver.findElement(nextBtn).click();
        
        // Step 4: Attachments (Skip or handle separately)
        wait.until(ExpectedConditions.elementToBeClickable(nextBtn)).click();
        
        // Step 5
        wait.until(ExpectedConditions.visibilityOfElementLocated(additionalNotesArea)).sendKeys("Test note");
        driver.findElement(nextBtn).click();
    }

    public void filterTickets(String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchField)).sendKeys(text);
    }

    public boolean isTicketInTable(String ticketTitle) {
        filterTickets(ticketTitle);
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='allTicketsTable']//tbody//tr"));
        return rows.size() > 0 && rows.get(0).getText().contains(ticketTitle);
    }
}
