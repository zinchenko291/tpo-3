package me.zinch.itmo.pageobject;

import me.zinch.itmo.pageobject.pages.SearchResultsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

class FiltersPageObjectTest extends SeleniumTest {

    @Test
    void filters() {
        driver.get("https://market.yandex.ru/search?text=%D1%82%D0%B5%D0%BB%D0%B5%D1%84%D0%BE%D0%BD");
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        PageFactory.initElements(driver, searchResultsPage);

        searchResultsPage.applyDeliveryTodayFilter();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(d -> searchResultsPage.isTodayTagPresented() ? Boolean.TRUE : null);
        Assertions.assertTrue(searchResultsPage.isTodayTagPresented());
    }

    @Test
    void priceCheck() {
        driver.get("https://market.yandex.ru/search?text=%D1%82%D0%B5%D0%BB%D0%B5%D1%84%D0%BE%D0%BD");
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        PageFactory.initElements(driver, searchResultsPage);

        searchResultsPage.clickListViewButton();
        searchResultsPage.setPriceMaxInput("10000");
        searchResultsPage.waitPreloadDone();

        var prices = searchResultsPage.getPrices();
        Assertions.assertTrue(prices.stream().allMatch(integer ->  integer <= 10000));
    }

    @Test
    void hertzCheck() {
        driver.get("https://market.yandex.ru/search?text=%D1%82%D0%B5%D0%BB%D0%B5%D0%B2%D0%B8%D0%B7%D0%BE%D1%80&hid=90639");
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        PageFactory.initElements(driver, searchResultsPage);

        searchResultsPage.clickListViewButton();
        searchResultsPage.clickFreqUpdate100Hz();
        searchResultsPage.waitPreloadDone();

        var hertzParams = searchResultsPage.getHertzParams();
        Assertions.assertTrue(hertzParams.stream().allMatch(s -> s.equals("10000")));
    }
}
