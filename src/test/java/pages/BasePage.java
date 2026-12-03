package pages;

import models.OrderLine;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    private final By rowName = By.cssSelector("td.cart_description a");
    private final By rowPrice = By.cssSelector("td.cart_price p");
    private final By rowQuantity = By.cssSelector("td.cart_quantity button");
    private final By rowTotal = By.cssSelector("td.cart_total p");

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void clickWhenReady(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected boolean isVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected List<OrderLine> readOrderLines(By rowsLocator) {
        List<OrderLine> lines = new ArrayList<>();
        List<WebElement> rows = driver.findElements(rowsLocator);
        for (WebElement row : rows) {
            lines.add(new OrderLine(
                            row.findElement(rowName).getText(),
                            row.findElement(rowPrice).getText(),
                            row.findElement(rowQuantity).getText(),
                            row.findElement(rowTotal).getText()
                    ));
        }
    return lines;
    }

    protected void waitForPageLoad() {
        wait.until(d -> ((JavascriptExecutor) d)
                .executeScript("return document.readyState").equals("complete"));
    }
}
