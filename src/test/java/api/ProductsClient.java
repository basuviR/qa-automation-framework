package api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;


public class ProductsClient {

    private final String baseUrl = ConfigReader.get("apiBaseUrl");


    public Response getAllProducts(){
        RequestSpecification request=given().baseUri(baseUrl);
        Response response= request.get("/productsList");
        return response;
    }


}
