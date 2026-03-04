package com.issuetracker.pages.manage_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ManageProjectPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By addProjectBtn = By.xpath("//button[contains(.,'Create Project')]");
    private By searchField = By.cssSelector("input[placeholder='Search']");
    private By projectTable = By.cssSelector("table");
    
    // Add Project Form
    private By projectNameField = By.id("name");
    private By projectDescriptionField = By.id("description");
    private By submitBtn = By.xpath("//button[contains(.,'Create')]");

    public ManageProjectPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickAddProject() {
        wait.until(ExpectedConditions.elementToBeClickable(addProjectBtn)).click();
    }

    public void addProject(String name, String description) {
        clickAddProject();
        wait.until(ExpectedConditions.visibilityOfElementLocated(projectNameField)).sendKeys(name);
        driver.findElement(projectDescriptionField).sendKeys(description);
        driver.findElement(submitBtn).click();
    }

    public void searchProject(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchField)).sendKeys(name);
    }

    public boolean isProjectInTable(String name) {
        searchProject(name);
        List<WebElement> rows = driver.findElements(By.xpath("//table//tbody//tr"));
        return rows.size() > 0 && rows.get(0).getText().contains(name);
    }
}
