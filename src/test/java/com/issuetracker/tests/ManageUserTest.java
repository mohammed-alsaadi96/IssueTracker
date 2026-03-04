package com.issuetracker.tests;

import com.issuetracker.base.BaseTest;
import com.issuetracker.pages.common.NavigationBar;
import com.issuetracker.pages.manage_user.ManageUserPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ManageUserTest extends BaseTest {

    @Test
    public void testUserCRUD() {
        loginAs("SUPERADMIN");
        NavigationBar nav = new NavigationBar(driver);
        nav.goToUsers();

        ManageUserPage userPage = new ManageUserPage(driver);
        String firstName = "Auto";
        String lastName = "User";
        String email = "auto.user" + System.currentTimeMillis() + "@example.com";

        // Create User
        System.out.println("Adding user: " + email);
        userPage.addUser(firstName, lastName, email, "Admin");
        Assert.assertTrue(userPage.isUserInTable(email), "User was not added successfully.");

        // Search User
        System.out.println("Searching for user: " + email);
        userPage.searchUser(email);
        Assert.assertTrue(userPage.isUserInTable(email), "User search failed.");

        // Edit User
        String updatedFirstName = "UpdatedAuto";
        System.out.println("Editing user: " + email + " to " + updatedFirstName);
        userPage.editUser(email, updatedFirstName);
        Assert.assertTrue(userPage.isUserInTable(updatedFirstName), "User edit failed.");

        // Delete User
        System.out.println("Deleting user: " + email);
        userPage.deleteUser(email);
        // Wait and check if not in table
        Assert.assertFalse(userPage.isUserInTable(email), "User deletion failed.");
    }
}
