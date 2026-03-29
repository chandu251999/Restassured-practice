package PracticeApi.Ecom;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class EcommerceApiTest {

    public static void main(String[] args) {

        //Login
        LoginReqPOJO reqPayload = new LoginReqPOJO();
        reqPayload.setUserEmail("pra.chandana3@gmail.com");
        reqPayload.setUserPassword("Test@123");

        RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/").setContentType(ContentType.JSON).build();
        RequestSpecification reqLogin = given().spec(req).body(reqPayload);

        LoginResPOJO resPayload = reqLogin.when().post("api/ecom/auth/login").then().extract().response().as(LoginResPOJO.class);
        String token = resPayload.getToken();
        String userId = resPayload.getUserId();
        System.out.println("Token: "+token );
        System.out.println("UserId: "+userId);

        //Add Product
        RequestSpecification addProductReqBase = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/").addHeader("authorization",token).build();

        RequestSpecification reqAddProduct = given().spec(addProductReqBase).formParam("productName","Grid").
                formParam("productAddedBy",userId).
                formParam("productCategory","fashion").
                formParam("productSubCategory","shirts").
                formParam("productPrice","11500").
                formParam("productDescription","Grid Originals").
                formParam("productFor","emplyoee").
                multiPart("productImage", new File("D:\\Apraava Mp Doc\\Grid Logo.png"));

        String resAddPRoduct = reqAddProduct.when().post("api/ecom/product/add-product").then().extract().response().asString();

        JsonPath js = new JsonPath(resAddPRoduct);
        String productId = js.getString("productId");
        System.out.println("Product ID: "+ productId);

        //Place Order
        RequestSpecification placeOrderReqBase = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/").addHeader("authorization",token)
                .setContentType(ContentType.JSON).build();

        OrderDetailsPOJO orderDetails = new OrderDetailsPOJO();
        orderDetails.setCountry("India");
        orderDetails.setProductOrderedId(productId);

        List<OrderDetailsPOJO> orderDetailsList = new ArrayList<>();
        orderDetailsList.add(orderDetails);

        OrderPOJO orders = new OrderPOJO();
        orders.setOrders(orderDetailsList);

        RequestSpecification placeOrderReq = given().log().all().spec(placeOrderReqBase).body(orders);

        String placeOrderRes = placeOrderReq.when().post("api/ecom/order/create-order").then().log().all().extract().response().asString();
        System.out.println("OrderStatus: " +placeOrderRes);
        JsonPath jp = new JsonPath(placeOrderRes);
        String orderId = jp.getString("orders[0]");
        System.out.println("OrderID: "+orderId);

        //Get Product Details
        RequestSpecification baseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/").
                addQueryParam("id",orderId).
                addHeader("authorization",token).build();

        RequestSpecification getProdReq = given().spec(baseReq);

        String getProdResp = getProdReq.when().get("api/ecom/order/get-orders-details").
                then().extract().response().asString();
        System.out.println("Order Details: "+getProdResp);

        //Delete Order
        RequestSpecification deleteBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/").
                addPathParam("productID",productId).
                addHeader("authorization",token).
                build();

        RequestSpecification deleteReq = given().spec(deleteBaseReq);

        String deleteRes = deleteReq.when().delete("api/ecom/product/delete-product/{productID}").
                then().extract().response().asString();

        System.out.println(deleteRes);
        JsonPath jsp = new JsonPath(deleteRes);
        String message = jsp.getString("message");
        Assert.assertEquals(message, "Product Deleted Successfully");

    }
}
