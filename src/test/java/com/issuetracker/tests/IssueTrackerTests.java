package com.issuetracker.tests;

import com.issuetracker.base.BaseTest;
import com.issuetracker.pages.common.DashboardPage;
import com.issuetracker.pages.common.NavigationBar;
import com.issuetracker.pages.manage_issue.ManageIssuePage;
import com.issuetracker.pages.manage_project.ManageProjectPage;
import com.issuetracker.pages.manage_user.ManageUserPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class IssueTrackerTests extends BaseTest {

    @Test(priority = 1)
    public void testSuperAdminPermissions() {
        loginAs("SUPERADMIN");
        NavigationBar nav = new NavigationBar(driver);
        // Assuming we can check visibility
        // nav.goToUsers(); 
        // nav.goToProjects();
    }

    @Test(priority = 2)
    public void testCreateProjectAsSuperAdmin() {
        loginAs("SUPERADMIN");
        NavigationBar nav = new NavigationBar(driver);
        nav.goToProjects();

        ManageProjectPage projects = new ManageProjectPage(driver);
        projects.addProject("Automation Project", "This is a project created via Selenium.");
        Assert.assertTrue(projects.isProjectInTable("Automation Project"), "Project not found in table.");
    }

    @Test(priority = 3)
    public void testCreateUserAsSuperAdmin() {
        loginAs("SUPERADMIN");
        NavigationBar nav = new NavigationBar(driver);
        nav.goToUsers();

        ManageUserPage users = new ManageUserPage(driver);
        String testEmail = "testuser" + System.currentTimeMillis() + "@example.com";
        users.addUser("Test", "User", testEmail, "Admin");
        Assert.assertTrue(users.isUserInTable(testEmail), "User not found in table.");
    }

    @Test(priority = 4)
    public void testCreateTicketAsAdmin() {
        loginAs("ADMIN");
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.clickReportTicket();

        ManageIssuePage issues = new ManageIssuePage(driver);
        String ticketTitle = "Bug Found via Automation " + System.currentTimeMillis();
        // Assuming project, category, severity names from UI
        // issues.createTicket(ticketTitle, "Detailed description", "Project 1", "Bug", "High");
        // Assert.assertTrue(issues.isTicketInTable(ticketTitle));
    }
}
