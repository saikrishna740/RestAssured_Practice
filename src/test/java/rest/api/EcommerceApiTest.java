package rest.api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.path.json.JsonPath;

import org.testng.Assert;
import rest.api.POJO.LoginRequest;
import rest.api.POJO.LoginResponce;
import rest.api.POJO.Orders;
import rest.api.POJO.orederDetails;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

public class EcommerceApiTest {
    public static void main(String[] args) {


        RequestSpecification request = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON)
                .build();

        // Login
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setUserEmail("saikavati197@gmail.com");
        loginRequest.setUserPassword("@Bunny1436");

        LoginResponce loginResponce = given().spec(request)
                .body(loginRequest)
                .when().post("/api/ecom/auth/login")
                .then().log().all()
                .extract().response().as(LoginResponce.class);

        String token = loginResponce.getToken();
        String userId = loginResponce.getUserId();
        System.out.println("Token: " + token);
        System.out.println("UserId: " + userId);


        String productId = "68f2951af669d6cb0a19ecc3";


        RequestSpecification createOrderBaseReq = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", "Bearer " + token)
                .setContentType(ContentType.JSON)
                .build();

        orederDetails orederDetails = new orederDetails();
        orederDetails.setCountry("India");
        orederDetails.setProductOrderedId(productId);

        List<orederDetails> ordersList = new ArrayList<>();
        ordersList.add(orederDetails);

        Orders order = new Orders();
        order.setOrders(ordersList);

        String responseAddOrder = given().log().all().spec(createOrderBaseReq)
                .body(order)
                .when().post("/api/ecom/order/create-order")
                .then().log().all().extract().response().asString();
        System.out.println("Order Response: " + responseAddOrder);


        RequestSpecification deleteOrderBaseReq = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", "Bearer " + token)
                .setContentType(ContentType.JSON)
                .build();

        String deleteproductrequest = given().log().all().spec(deleteOrderBaseReq)
                .pathParam("productId", productId)
                .when().delete("/api/ecom/product/delete-product/{productId}")
                .then().log().all().extract().response().asString();

        JsonPath js1 = new JsonPath(deleteproductrequest);
        Assert.assertEquals(js1.getString("message"), "Product deleted Sucessfully");
    }
}
