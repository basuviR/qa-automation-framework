package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderConfirmationPage extends BasePage {

    private final By orderPlacedHeading = By.xpath("//h2[@data-qa='order-placed']");


    public OrderConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isShown() {
        return isVisible(orderPlacedHeading);
    }

}
