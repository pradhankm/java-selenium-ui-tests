package com.hexonix.ui.tests;

import com.hexonix.ui.core.DriverFactory;
import com.hexonix.ui.pages.LoginPage;
import com.hexonix.ui.pages.SecureAreaPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTests {

    private WebDriver driver;

    @BeforeEach
    void setup() {
        driver = DriverFactory.createChrome();
    }

    @AfterEach
    void teardown() {
        if (driver != null) driver.quit();
    }

    @Test
    void successful_login_should_show_secure_area() {
        LoginPage login = new LoginPage(driver).open();
        SecureAreaPage secure = login
                .enterUsername("tomsmith")
                .enterPassword("SuperSecretPassword!")
                .submitExpectSuccess();

        assertTrue(secure.headerText().contains("Secure Area"));
        assertTrue(secure.flashMessage().toLowerCase().contains("you logged into a secure area"));
    }

    @Test
    void invalid_password_should_show_error_message() {
        LoginPage login = new LoginPage(driver).open();
        login.enterUsername("tomsmith")
             .enterPassword("wrong")
             .submitExpectFailure();

        assertTrue(login.flashMessage().toLowerCase().contains("your password is invalid"));
    }
}
