package pages;

import models.OrderLine;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CheckoutPage extends BasePage {


    private final By productRows = By.xpath(
            "//div[@id='cart_info']//tbody/tr[starts-with(@id,'product-')]");
    private final By totalAmount = By.xpath(
            "//div[@id='cart_info']//tbody/tr[not(starts-with(@id,'product-'))]//p[@class='cart_total_price']");
    private final By placeOrderButton = By.xpath("//a[@href='/payment']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public List<OrderLine> getOrderLines() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productRows));   // page has loaded
        return readOrderLines(productRows);
    }

    public int getTotalAmount() {
        String amount = driver.findElement(totalAmount).getText();
        return Integer.parseInt(amount.replaceAll("[^0-9]", ""));
    }

    public PaymentPage placeOrder() {
        clickWhenReady(placeOrderButton);
        return new PaymentPage(driver);
    }

}
