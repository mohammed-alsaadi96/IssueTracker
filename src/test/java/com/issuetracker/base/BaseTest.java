package com.issuetracker.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;
    protected Properties props;
    protected WebDriverWait wait;

    public BaseTest() {
        try {
            props = new Properties();
            FileInputStream fis = new FileInputStream("src/test/resources/config/config.properties");
            props.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @BeforeMethod
    public void setUp(ITestContext context) {
        String browser = props.getProperty("browser", "chrome");
        boolean headless = Boolean.parseBoolean(props.getProperty("headless", "true"));
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            if (headless) {
                options.addArguments("--headless=new");
            }
            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        context.setAttribute("driver", driver);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(props.getProperty("implicit.wait", "10"))));
        wait = new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(props.getProperty("explicit.wait", "20"))));
        driver.get(props.getProperty("url"));
    }

//    @AfterMethod
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }

    public void loginAs(String role) {
        String username = "";
        String password = "";

        if (role.equalsIgnoreCase("SUPERADMIN")) {
            username = props.getProperty("superadmin.username");
            password = props.getProperty("superadmin.password");
        } else if (role.equalsIgnoreCase("ADMIN")) {
            username = props.getProperty("admin.username");
            password = props.getProperty("admin.password");
        } else if (role.equalsIgnoreCase("CLIENT")) {
            username = props.getProperty("client.username");
            password = props.getProperty("client.password");
        }

        com.issuetracker.pages.common.LoginPage loginPage = new com.issuetracker.pages.common.LoginPage(driver);
        loginPage.login(username, password);
    }
}
