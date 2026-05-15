package me.zinch.itmo.pageobject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchResultsPage extends MainPage {
    @FindBy(css = "div.oDwSf.position_center")
    private WebElement blockingOverlay;

    @FindBy(xpath = "//button[contains(.,'В корзину')]")
    private WebElement addToCartButton;

    @FindBy(xpath = "//div[@data-zone-name='filters']//fieldset[contains(.,'Срок доставки')]//a[contains(.,'Сегодня')]")
    private WebElement deliveryTodayFilter;

    @FindBy(xpath = "(//div[@data-zone-name='filters']//fieldset[contains(.,'Цена, ₽')]//input)[2]")
    private WebElement priceMaxInput;

    @FindBy(xpath = "//div[@data-zone-name='filters']//fieldset[contains(.,'Частота обновления')]//a[contains(.,'100 Гц')]")
    private WebElement frequencyUpdate100Hz;

    @FindBy(xpath = "//button[@aria-label='Представление в виде списка']")
    private WebElement listViewButton;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public void waitToClick() {
        logger.info("Waiting add-to-cart button to be clickable");
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                ExpectedConditions.elementToBeClickable(addToCartButton)
        );
    }

    public void addToCart() {
        logger.info("Clicking add-to-cart button");
        waitBlockingOverlayGone();
        addToCartButton.click();
    }

    public boolean isPopupPresented() {
        return !driver.findElements(By.xpath("//a[contains(.,'Товар успешно добавлен в корзину')]")).isEmpty();
    }

    public void applyDeliveryTodayFilter() {
        logger.info("Applying delivery-today filter");
        deliveryTodayFilter.click();
    }

    public boolean isTodayTagPresented() {
        return !driver.findElements(By.xpath("//span[contains(., 'Сегодня')]")).isEmpty();
    }

    public List<String> getFilters() {
        return driver.findElements(
                By.xpath("//div[@data-zone-name='filters']//fieldset")
        )
                .stream()
                .map(WebElement::getText)
                .toList();
    }

    public void setPriceMaxInput(String value) {
        logger.info(() -> "Setting max price filter value: " + value);
        priceMaxInput.click();
        priceMaxInput.sendKeys(value);
    }

    public List<Integer> getPrices() {
        return driver.findElements(By.xpath("(//span[@data-auto='snippet-price-current']/span)[1]"))
                .stream()
                .map(WebElement::getText)
                .map(text -> text.replaceAll("[  ]", ""))
                .map(Integer::parseInt)
                .toList();
    }

    public void clickFreqUpdate100Hz() {
        logger.info("Clicking 100Hz frequency filter");
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                ExpectedConditions.visibilityOf(frequencyUpdate100Hz)
        );
        frequencyUpdate100Hz.click();
    }

    public void waitPreloadDone() {
        logger.info("Waiting preloader to disappear");
        By preloader = By.xpath("//div[@data-auto='preloader']");

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(preloader));
        logger.info("Preloader disappeared");
    }

    private void waitBlockingOverlayGone() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.invisibilityOf(blockingOverlay));
        } catch (TimeoutException ignored) {
            logger.info("Blocking overlay is still visible after timeout");
        }
    }

    public void clickListViewButton() {
        logger.info("Clicking list view button");
        listViewButton.click();
    }

    public List<String> getHertzParams() {
        return driver.findElements(By.xpath("//div[@data-zone-name='productSnippet']//span[normalize-space()='Частота обновления:']/following-sibling::span"))
                .stream()
                .map(WebElement::getText)
                .toList();
    }

    public boolean checkCart(List<String> names) {
        boolean result = driver.findElements(By.xpath("//div[@id='cart-grouped-wrapper-content']//span[@data-auto='snippet-title']"))
                .stream()
                .map(WebElement::getText)
                .allMatch(names::contains);
        logger.info(() -> "Cart contains expected names: " + result);
        return result;
    }

    public String addToCartElement(int index) {
        logger.info("Adding first two product snippets to cart");
        List<WebElement> cart = driver.findElements(By.xpath("//div[@data-zone-name='productSnippet']"));
        if (index >= cart.size()) throw new RuntimeException("Not enough elements");
        WebElement element = cart.get(index);
        String name = element.findElement(By.xpath("//span[@data-auto='snippet-title']")).getText();
        element.findElement(By.xpath("//button[contains(.,'В корзину')]")).click();
        return name;
    }
}
