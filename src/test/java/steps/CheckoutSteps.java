package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.OrderLine;
import org.openqa.selenium.WebDriver;
import pages.*;
import utils.DriverFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CheckoutSteps {

    private WebDriver driver = DriverFactory.getDriver();
    private CartPage cartPage = new CartPage(driver);
    private HeaderComponent header = new HeaderComponent(driver);
    private CheckoutPage checkoutPage = new CheckoutPage(driver);
    private List<OrderLine> cartLines;
    private PaymentPage paymentPage;
    private OrderConfirmationPage confirmationPage;


    @When("the user proceeds to checkout from the cart")
    public void theUserProceedsToCheckoutFromTheCart() {
        header.openCart();
        cartLines = cartPage.getOrderLines();
        cartPage.proceedToCheckout();
    }

    @Then("a popup asks the user to register or log in")
    public void aPopupAsksTheUserToRegisterOrLogIn() {
        assertTrue(cartPage.isLoginPromptShown(),
                "Expected the Register / Login popup after Proceed To Checkout, but it was not visible");
    }

    @Then("the popup offers to continue on the cart")
    public void thePopupOffersToContinueOnTheCart() {
        assertTrue(cartPage.isContinueOnCartShown(), "Expected a Continue On Cart button in the popup, but it was not visible");
    }

    @Given("the user's cart is empty")
    public void theUserSCartIsEmpty() {
        header.openCart();
        cartPage.emptyCart();
    }

    @Then("the order review lists the same products, prices and quantities as the cart")
    public void theOrderReviewListsTheSameProductsPricesAndQuantitiesAsTheCart() {
        assertFalse(cartLines.isEmpty(), "The cart was empty ,so there was nothing to compare");
        assertEquals(cartLines, checkoutPage.getOrderLines(),
                "The order review does not match the cart");
    }

    @Then("the total amount equals the sum of the row totals")
    public void theTotalAmountEqualsTheSumOfTheRowTotals() {
        int sum = 0;
        for (OrderLine line : checkoutPage.getOrderLines()) {
            sum += toNumber(line.total());
        }
        assertEquals(sum, checkoutPage.getTotalAmount(), "Total Amount should equal the sum of the row totals");
    }

    @When("the user places the order")
    public void theUserPlacesTheOrder() {
        paymentPage = checkoutPage.placeOrder();
        assertTrue(paymentPage.isShown(), "Payment page did not open");
    }

    @When("the user pays with the test card")
    public void theUserPaysWithTheTestCard() {
        confirmationPage = paymentPage.payWith("Test User", "4111111111111111", "123", "12", "2030");
    }

    @Then("a message confirms the order was placed")
    public void aMessageConfirmsTheOrderWasPlaced() {
        assertTrue(confirmationPage.waitUntilShown(), "Order Placed! message not shown");
    }

    @Then("the cart is empty after the order")
    public void theCartIsEmptyAfterTheOrder() {
        header.openCart();
        assertTrue(cartPage.isEmpty(), "Cart is not empty after the order");
    }

    @When("the user confirms payment without entering card details")
    public void theUserConfirmsPaymentWithoutEnteringCardDetails() {
        paymentPage.clickPay();

    }

    @Then("the payment page is still shown")
    public void thePaymentPageIsStillShown() {

        assertTrue(paymentPage.isShown(), "Expected to stay on Payment Page, but it moved on");
    }

    @And("the Name on Card field asks to be filled in")
    public void theNameOnCardFieldAsksToBeFilledIn() {
        assertFalse(paymentPage.getNameOnCardValidationMessage().isEmpty(), "Expected a 'please fill in' message on Name on Card, but there was none");
    }

    @And("no order confirmation is shown")
    public void noOrderConfirmationIsShown() {
        assertFalse(new OrderConfirmationPage(driver).isShownWithoutWaiting(), "Order placed! Eventhough the card fields were empty");
    }


    private int toNumber(String text) {
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }
}
