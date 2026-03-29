package PracticeApi.RestiApiStart;

import PracticeApi.files.payloads;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import static io.restassured.RestAssured.*; //this import is added because some of the static methods should be called like this i.e given
import static org.hamcrest.Matchers.*; // this import is added because some of the static methods should be called like this i.e equalTo

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Maps {
    public static void main(String[] args) {

        //Validate if Add Place API is working as expected

        //given : all input details
        //when : submit the API -> resource and http methods
        //Then: validate the response

        RestAssured.baseURI = "https://rahulshettyacademy.com";
        String response = given().log().all().
                queryParam("key","qaclick123")
                .header("Content-Type","application/json")
                .body(payloads.addPlace())
                .when().post("/maps/api/place/add/json")
                .then().assertThat() // then().log().all() -> this can be used in this step if you want to log the response
                .statusCode(200)
                .body("scope",equalTo("APP"))
                .header("Content-Type","application/json;charset=UTF-8")
                .extract().response().asString();

        // Add Place-> Update Place with new address -> get place to validate if new address is present in response
        System.out.println(response);
        JsonPath js= new JsonPath(response);
        String placeId = js.getString("place_id");
        System.out.println(placeId);

        //Update place
        String newAddress = "70 winter walk, USA";
        given().log().all()
                .queryParam("key","qaclick123")
                .header("Content-Type","application/json")
                .body("{\n" +
                        "    \"place_id\": \""+placeId+"\",\n" +
                        "    \"address\": \""+newAddress+"\",\n" +
                        "    \"key\": \"qaclick123\"\n" +
                        "}")
                .when().put("/maps/api/place/update/json")
                .then().log().all().assertThat().statusCode(200)
                .assertThat().body("msg", equalTo("Address successfully updated"));

        //Get Place to validate whether
        String getPlaceResponse = given().log().all()
                .queryParam("key","qaclick123")
                .queryParam("place_id",placeId)
                .when().get("/maps/api/place/get/json")
                .then().log().all().assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath js1 = new JsonPath(getPlaceResponse);
        String actualAddress = js1.getString("address");
        System.out.println(actualAddress);

        Assert.assertEquals(actualAddress,newAddress);
    }
}