package com.hexonix.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;

    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginBtn = By.cssSelector("button[type='submit']");
    private final By flash = By.id("flash");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage open() {
        driver.get("https://the-internet.herokuapp.com/login");
        return this;
    }

    public LoginPage enterUsername(String value) {
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(value);
        return this;
    }

    public LoginPage enterPassword(String value) {
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(value);
        return this;
    }

    public SecureAreaPage submitExpectSuccess() {
        driver.findElement(loginBtn).click();
        return new SecureAreaPage(driver);
    }

    public LoginPage submitExpectFailure() {
        driver.findElement(loginBtn).click();
        return this;
    }

    public String flashMessage() {
        return driver.findElement(flash).getText();
    }
}
