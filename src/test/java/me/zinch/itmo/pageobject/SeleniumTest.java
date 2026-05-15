package me.zinch.itmo.pageobject;

import me.zinch.itmo.pageobject.common.CookieParser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

abstract class SeleniumTest {
    protected WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new FirefoxDriver();
        try {
            new CookieParser().setCookieFromResources(driver, "yandex.txt");
        } catch (Exception ignored) {}
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}
