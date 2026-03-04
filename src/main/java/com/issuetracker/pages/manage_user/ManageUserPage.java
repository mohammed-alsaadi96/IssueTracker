package com.issuetracker.pages.manage_user;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ManageUserPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By addUserBtn = By.xpath("//button[contains(.,'New User')]");
    private By searchField = By.cssSelector("input[placeholder='Search']");
    private By userTable = By.cssSelector("table");
    
    // Add User Form
    private By userNameField = By.id("userName");
    private By firstNameField = By.id("firstName");
    private By lastNameField = By.id("lastName");
    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By confirmPasswordField = By.id("confirmPassword");
    private By adminRoleRadio = By.xpath("//label[contains(.,'Admin')]");
    private By submitBtn = By.xpath("//button[contains(.,'Save')]");
    private By updateBtn = By.xpath("//button[contains(.,'Update')]");
    private By deleteIcon = By.xpath("//img[@alt='Remove']");
    private By confirmDeleteBtn = By.cssSelector(".modal-content .green-btn");

    public ManageUserPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickAddUser() {
        wait.until(ExpectedConditions.elementToBeClickable(addUserBtn)).click();
    }

    public void addUser(String firstName, String lastName, String email, String role) {
        clickAddUser();
        wait.until(ExpectedConditions.visibilityOfElementLocated(userNameField)).sendKeys(firstName + lastName);
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys("P@ssw0rd123");
        driver.findElement(confirmPasswordField).sendKeys("P@ssw0rd123");
        
        // Select admin role using JS click to avoid interception
        WebElement roleElement = wait.until(ExpectedConditions.presenceOfElementLocated(adminRoleRadio));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", roleElement);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", roleElement);
        
        WebElement submit = driver.findElement(submitBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
    }

    public void searchUser(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchField)).sendKeys(email);
    }

    public boolean isUserInTable(String email) {
        searchUser(email);
        List<WebElement> rows = driver.findElements(By.xpath("//table//tbody//tr"));
        return rows.size() > 0 && rows.get(0).getText().contains(email);
    }

    public void editUser(String email, String newFirstName) {
        searchUser(email);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//td[contains(text(),'" + email + "')]/preceding-sibling::td/a"))).click();
        WebElement firstName = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        firstName.clear();
        firstName.sendKeys(newFirstName);
        driver.findElement(updateBtn).click();
    }

    public void deleteUser(String email) {
        searchUser(email);
        wait.until(ExpectedConditions.elementToBeClickable(deleteIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteBtn)).click();
    }
}
