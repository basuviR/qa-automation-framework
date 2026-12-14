package steps;

import api.ProductsClient;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class ProductsApiSteps {

    private static final Log log = LogFactory.getLog(ProductsApiSteps.class);
    private Response response;
    private final ProductsClient productsClient = new ProductsClient();
    List<Object> productsList;

    @When("the user requests all products")
    public void theUserRequestsAllProducts() {
        response=productsClient.getAllProducts();
    }

    @Then("the response code is {int}")
    public void theResponseCodeIs(int expectedCode) {
        int actualCode=response.jsonPath().getInt("responseCode");
        assertEquals(expectedCode, actualCode, "Wrong responseCode in the response body");
    }

    @And("the list has at least one product")
    public void theListHasAtLeastOneProduct() {
        productsList = response.jsonPath().getList("products");
        assertNotNull(productsList, "No 'products' field in the response body");
        assertFalse(productsList.isEmpty(),"The 'products' list in the response body is empty");
    }

    @And("every product has a name and price")
    public void everyProductHasANameAndPrice() {
        List<Map<String, Object>> lists = response.jsonPath().getList("products");

        for(Map<String,Object>list : lists){
            Object id= list.get("id");
            Object name=list.get("name");
            Object price=list.get("price");
            assertTrue(name != null && !name.toString().isBlank(),"Product " + id + " has missing name or blank");
            assertTrue(price !=null && price.toString().startsWith("Rs."),"Product " + id + " has missing or invalid price");
        }
    }
}
