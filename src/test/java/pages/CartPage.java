package pages;

import models.OrderLine;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage extends BasePage {


    // locators

    private final By cartTable = By.xpath("//table[@id='cart_info_table']");
    private final By cartRows = By.xpath("//table[@id='cart_info_table']//tbody/tr");
    private final String rowXpath = "//table[@id='cart_info_table']//tbody/tr[.//a[text()='%s']]";
    private final By emptyCartMessage = By.xpath("//span[@id='empty_cart']");

    private final By proceedToCheckoutButton = By.cssSelector(".check_out");
    private final By loginPromptLink = By.xpath("//p/a[@href='/login']");
    private final By continueOnCartButton = By.cssSelector(".close-checkout-modal");
    private final By removeButton = By.cssSelector(".cart_quantity_delete");


    // constructor
    public CartPage(WebDriver driver) {
        super(driver);
    }

    // getters
    public int getRowCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartTable));
        return driver.findElements(cartRows).size();
    }

    public int getPrice(String productName) {
        By price = By.xpath(String.format(rowXpath, productName)
                + "//td[contains(@class,'cart_price')]");
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(price)).getText();
        return toNumber(text);
    }

    public int getQuantity(String productName) {
        By quantity = By.xpath(String.format(rowXpath, productName) + "//td[contains(@class,'cart_quantity')]");
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(quantity)).getText();
        return toNumber(text);
    }

    public int getTotal(String productName) {
        By total = By.xpath(String.format(rowXpath, productName) + "//td[contains(@class,'cart_total')]");
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(total)).getText();
        return toNumber(text);
    }

    public String getEmptyCartMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)).getText();
    }

    // actions
    public void removeProduct(String productName) {
        By row = By.xpath(String.format(rowXpath, productName));
        By deleteLink = By.xpath(String.format(rowXpath, productName)
                + "//td[contains(@class,'cart_delete')]//a");

        wait.until(ExpectedConditions.elementToBeClickable(deleteLink)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(row));
    }

    // Click Proceed To Checkout
    public void proceedToCheckout() {
        clickWhenReady(proceedToCheckoutButton);

    }

    // Is the popup's Register / Login link visible?
    public boolean isLoginPromptShown() {
        return isVisible(loginPromptLink);
    }

    // Is the popup's Continue On Cart button visible?
    public boolean isContinueOnCartShown() {
        return isVisible(continueOnCartButton);
    }

    public void emptyCart() {

        wait.until(ExpectedConditions.urlContains("view_cart"));
        waitForPageLoad();
        List<WebElement> rows = driver.findElements(cartRows);

        while (!rows.isEmpty()) {
            WebElement firstRow = rows.get(0);
            firstRow.findElement(removeButton).click();
            wait.until(ExpectedConditions.stalenessOf(firstRow));
            rows = driver.findElements(cartRows);
        }
    }

    public List<OrderLine> getOrderLines() {
        return readOrderLines(cartRows);
    }

    public boolean isEmpty(){
        return isVisible(emptyCartMessage);
    }

    public boolean isProceedToCheckoutShown() {
        List<WebElement> buttons = driver.findElements(proceedToCheckoutButton);
        return !buttons.isEmpty() && buttons.get(0).isDisplayed();
    }

    private int toNumber(String text) {
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }


}