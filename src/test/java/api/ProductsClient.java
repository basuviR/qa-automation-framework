package api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;


public class ProductsClient {

    private final String baseUrl = ConfigReader.get("apiBaseUrl");
    private  String searchProduct;


    public Response getAllProducts(){
        RequestSpecification request=given().baseUri(baseUrl);
        Response response= request.get("/productsList");
        return response;
    }

    public Response searchProducts(String itemName){
        RequestSpecification request=given().baseUri(baseUrl).formParam("search_product",itemName);
        Response response=request.post("/searchProduct");
        return response;
    }

    public Response searchProductsWithoutWord(){
        RequestSpecification request=given().baseUri(baseUrl);
        Response response=request.post("/searchProduct");
        return response;
    }
    public Response postToProductsList(){
        RequestSpecification request=given().baseUri(baseUrl);
        Response response=request.post("/productsList");
        return response;
    }


}
