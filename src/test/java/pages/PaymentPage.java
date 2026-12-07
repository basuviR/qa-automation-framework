package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class PaymentPage extends BasePage {
    private final By nameOnCard = By.xpath("//input[@data-qa='name-on-card']");
    private final By cardNumber = By.xpath("//input[@data-qa='card-number']");
    private final By cvc = By.xpath("//input[@data-qa='cvc']");
    private final By expiryMonth = By.xpath("//input[@data-qa='expiry-month']");
    private final By expiryYear = By.xpath("//input[@data-qa='expiry-year']");
    private final By payButton = By.xpath("//button[@data-qa='pay-button']");
    private PaymentPage paymentPage;

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    public boolean isShown() {
        return isVisible(payButton);
    }

    public OrderConfirmationPage payWith(String name, String number, String cvcode, String month, String year) {
        type(nameOnCard, name);
        type(cardNumber, number);
        type(cvc, cvcode);
        type(expiryMonth, month);
        type(expiryYear, year);
        clickWhenReady(payButton);
        return new OrderConfirmationPage(driver);
    }

    public void clickPay() {
        clickWhenReady(payButton);
    }

    public String getNameOnCardValidationMessage() {
        return driver.findElement(nameOnCard).getDomProperty("validationMessage");
    }



    private void type(By locator, String text) {
        var field = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        field.clear();
        field.sendKeys(text);
    }
}
