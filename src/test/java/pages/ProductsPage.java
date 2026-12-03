package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.DriverFactory;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BasePage {

    // ---------- locators ----------
    private final By searchBox = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By heading = By.cssSelector(".features_items h2.title");
    private final By productNames = By.cssSelector(".productinfo p");
    private final String cardXpath = "//div[contains(@class,'single-products')][.//p[text()='%s']]";
    private final String overlayAddToCartXpath =
            "//div[contains(@class,'product-image-wrapper')][.//p[text()='%s']]"
                    + "//div[contains(@class,'product-overlay')]//a[contains(@class,'add-to-cart')]";
    private final String productInfoAddToCartXpath =
            "//div[contains(@class,'productinfo')][p[text()='%s']]//a[contains(@class,'add-to-cart')]";

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    // ---------- actions ----------
    public void open() {
        driver.get(ConfigReader.get("baseURL") + "/products");
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
    }

    public void searchFor(String word) {

        WebElement box = driver.findElement(searchBox);
        box.clear();
        box.sendKeys(word);
        clickWhenReady(searchButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
    }

    public void openProductDetails(String productName) {
        clickWhenReady(viewProductLinkFor(productName));

    }

    // ---------- getters ----------
    public String getHeadingText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(heading)).getText();
    }

    public List<String> getProductNames() {

        List<WebElement> elements = driver.findElements(productNames);
        List<String> names = new ArrayList<>();
        for (WebElement element : elements) {
            names.add(element.getText());
        }
        return names;
    }

    // ---------- private helpers ----------
    private By viewProductLinkFor(String productName) {

        return By.xpath(" //div[contains(@class,'product-image-wrapper')][.//p[text()='" + productName + "']]//a[contains(text(),'View Product')]");
    }



        public void addToCart(String productName) {
            waitForPageLoad();
            By addToCartButton = By.xpath(String.format(productInfoAddToCartXpath, productName));

            // 1. find the grey Add to cart button on the product's card
            WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartButton));

            // 2. click it with JavaScript: no hover, so no sliding overlay to miss
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

            // 3. close the popup (this still proves the site reacted)
            new CartPopupComponent(driver).continueShopping();
        }


}
