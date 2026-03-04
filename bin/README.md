# Selenium Java Automation Framework - Issue Tracker

This framework is built using the Page Object Model (POM) design pattern to automate testing for the QBS Issue Tracker System.

## Project Structure
- **base**: Contains `BaseTest.java` for driver setup and teardown.
- **pages**: Modular Page Object classes (Common, Manage Issue, Manage User, etc.).
- **tests**: Functional test classes using TestNG.
- **utils**: Helpher classes (Wait, Screenshots, ExtentReports).

## How to Run
1. Ensure Java 11+ and Maven are installed.
2. Update `src/test/resources/config/config.properties` if needed.
3. Run tests via Maven:
   ```bash
   mvn clean test
   ```
   Or run specific test using `testng.xml`.

## Key Features
- **Role-based Selection**: Tests allow choosing roles using `loginAs()`.
- **Modular Pages**: Each page object is independent and includes its own locators and actions.
- **Validation**: Role-based permissions are verified for visibility and accessibility.
- **Reporting**: ExtentReports integration (configured in `testng.xml` and `BaseTest`).

## Visible Features by Role
- **SuperAdmin**: Full access to Users, Projects, Notifications, Archives.
- **Admin**: Access to Projects and Tickets.
- **Client**: Access to Tickets and Home.
