package me.zinch.itmo.pageobject;

import me.zinch.itmo.pageobject.pages.SearchResultsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

class AddToCartPageObjectTest extends SeleniumTest {
    @Test
    void addToCart() {
        driver.get("https://market.yandex.ru/search?text=%D1%82%D0%B5%D0%BB%D0%B5%D1%84%D0%BE%D0%BD");
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        PageFactory.initElements(driver, searchResultsPage);

        searchResultsPage.unlockPage();
        searchResultsPage.clickListViewButton();
        searchResultsPage.waitPreloadDone();
        searchResultsPage.waitToClick();
        searchResultsPage.addToCart();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(
                org.openqa.selenium.By.xpath("//a[contains(.,'Товар успешно добавлен в корзину')]")
        ));
        Assertions.assertTrue(searchResultsPage.isPopupPresented());
    }

    @Test
    void checkCartItems() {
        driver.get("https://market.yandex.ru/search?text=%D1%82%D0%B5%D0%BB%D0%B5%D1%84%D0%BE%D0%BD");
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        PageFactory.initElements(driver, searchResultsPage);

        searchResultsPage.login();
        searchResultsPage.waitForPageLoad();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/search"));
        sleepOneSecond();

        searchResultsPage.clickListViewButton();
        sleepOneSecond();
        searchResultsPage.waitPreloadDone();

        List<String> names = List.of(
                searchResultsPage.addToCartElement(0),
                searchResultsPage.addToCartElement(1)
        );

        searchResultsPage.clickCartButton();

        Assertions.assertTrue(searchResultsPage.checkCart(names));
    }



    private void sleepOneSecond() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}
