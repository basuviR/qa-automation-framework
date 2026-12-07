package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;



public class OrderConfirmationPage extends BasePage {

    private final By orderPlacedHeading = By.xpath("//h2[@data-qa='order-placed']");


    public OrderConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public boolean waitUntilShown() {
        return isVisible(orderPlacedHeading);
    }

    public boolean isShownWithoutWaiting(){
      List<WebElement> headings =driver.findElements(orderPlacedHeading);
      return !headings.isEmpty()&& headings.get(0).isDisplayed();
    }

}
