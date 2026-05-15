package me.zinch.itmo.pageobject;

import me.zinch.itmo.pageobject.pages.MainPage;
import me.zinch.itmo.pageobject.pages.SearchResultsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

class SearchPageObjectTest extends SeleniumTest {

    @Test
    void searchShowsFilters() {
        search("телефон");
    }

    private void search(String query) {
        driver.get("https://market.yandex.ru/");
        MainPage mainPage = new MainPage(driver);
        PageFactory.initElements(driver, mainPage);

        mainPage.unlockPage();
        mainPage.search(query);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/search"));
        Assertions.assertTrue(mainPage.isSearchFiltersPresented());
    }

    @Test
    void phoneSearchFilters() {
        search("телефон");
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        PageFactory.initElements(driver, searchResultsPage);

        List<String> filterNames = List.of("Бренд", "Линейка", "Операционная система", "Диагональ", "Тип корпуса", "Разрешение экрана");
        var currentFilters = searchResultsPage.getFilters();
        Assertions.assertTrue(filterNames.containsAll(currentFilters));
    }

    @Test
    void tvSearchFilters() {
        search("телевизор");

        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        PageFactory.initElements(driver, searchResultsPage);

        List<String> filterNames = List.of("Бренд", "Разрешение HD", "Частота обновления", "Тип матрицы", "Операционная система");
        var currentFilters = searchResultsPage.getFilters();
        Assertions.assertTrue(filterNames.containsAll(currentFilters));
    }
}
