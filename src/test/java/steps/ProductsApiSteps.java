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

    @When("the user searches the products API for {string}")
    public void theUserSearchesTheProductsAPIFor(String itemName) {
        response=productsClient.searchProducts(itemName);
    }

    @And("every product's name or category contains {string}")
    public void everyProductNameOrCategoryContains(String itemName) {
        List<String> names =response.jsonPath().getList("products.name");
        List<String> categories = response.jsonPath().getList("products.category.category");
        String word = itemName.toLowerCase();

        for(int i=0;i<names.size();i++){
           String name=names.get(i).toLowerCase();
           String category=categories.get(i).toLowerCase();
            assertTrue((name.contains(word)|| (category.contains(word))) ,
                    "Product '" + names.get(i) + "' has '" + itemName + "' in neither its name nor its category ('" + categories.get(i) + "')");

            }
        }

    @When("the user searches the products API without a search word")
    public void theUserSearchesTheProductsAPIWithoutASearchWord() {
        response=productsClient.searchProductsWithoutWord();
    }

    @And("the message is {string}")
    public void theMessageIs(String expectedMessage) {
        String actualMessage=response.jsonPath().getString("message");
        assertEquals(expectedMessage,actualMessage,"Wrong message in the response body");
    }

    @When("the user requests all products with an unsupported method")
    public void theUserRequestsAllProductsWithAnUnsupportedMethod() {
        response=productsClient.postToProductsList();
    }
}



