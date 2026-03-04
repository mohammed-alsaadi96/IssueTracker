package com.issuetracker.tests;

import com.issuetracker.base.BaseTest;
import com.issuetracker.pages.common.DashboardPage;
import com.issuetracker.pages.common.LoginPage;
import com.issuetracker.pages.common.NavigationBar;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testSuperAdminLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(props.getProperty("superadmin.username"), props.getProperty("superadmin.password"));

        DashboardPage dashboard = new DashboardPage(driver);
        Assert.assertTrue(dashboard.isWelcomeMessageDisplayed(), "Dashboard not visible for Super Admin.");
    }

    @Test
    public void testAdminLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(props.getProperty("admin.username"), props.getProperty("admin.password"));

        DashboardPage dashboard = new DashboardPage(driver);
        Assert.assertTrue(dashboard.isWelcomeMessageDisplayed(), "Dashboard not visible for Admin.");
    }

    @Test
    public void testClientLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(props.getProperty("client.username"), props.getProperty("client.password"));

        DashboardPage dashboard = new DashboardPage(driver);
        Assert.assertTrue(dashboard.isWelcomeMessageDisplayed(), "Dashboard not visible for Client.");
    }

    @Test
    public void testRolePermissionsAccess() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(props.getProperty("client.username"), props.getProperty("client.password"));

        NavigationBar nav = new NavigationBar(driver);
        // Clients should not have access to Manage Users
        // This is a placeholder check
        // Assert.assertFalse(nav.isManageUsersVisible(), "Manage Users visible for Client.");
    }
}
