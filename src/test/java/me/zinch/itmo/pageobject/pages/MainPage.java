package me.zinch.itmo.pageobject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;
import java.util.logging.Logger;

public class MainPage {
    protected final WebDriver driver;
    protected final Logger logger = Logger.getLogger(getClass().getName());

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(xpath = "//div[@id='/content/header/header']/header/div/div/div/noindex/nav")
    private WebElement mainHeader;

    @FindBy(xpath = "//*[@id='header-search']")
    private WebElement searchField;

    @FindBy(xpath = "//button[contains(., 'Найти')]")
    private WebElement searchButton;

    @FindBy(xpath = "//a[contains(., 'Войти')]")
    private WebElement loginButton;

    @FindBy(xpath = "//div[@data-zone-name='cart']")
    private WebElement cartButton;

    public void unlockPage() {
        logger.info("Unlocking main page header");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(mainHeader));
        mainHeader.click();
    }

    public void search(String query) {
        logger.info(() -> "Searching for query: " + query);
        searchField.sendKeys(query);
        searchButton.click();
    }

    public boolean isSearchFiltersPresented() {
        return !driver.findElements(By.xpath("//div[@data-grabber='SearchFilters']")).isEmpty();
    }

    public void clickLogin() {
        logger.info("Clicking login button");
        loginButton.click();
    }

    public void login() {
        logger.info("Starting login flow");
        clickLogin();
        new WebDriverWait(driver, Duration.ofSeconds(600))
                .until(
                        ExpectedConditions.not(ExpectedConditions.urlContains("passport.yandex.ru"))
                );
        logger.info("Login flow finished");
    }

    public void clickCartButton() {
        logger.info("Clicking cart button");
        cartButton.click();
    }

    public void waitForPageLoad() {
        logger.info("Waiting for page load to complete");
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(webDriver ->
                Objects.equals(((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState"), "complete")
        );
        logger.info("Page load completed");
    }
}
