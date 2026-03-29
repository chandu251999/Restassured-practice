package PracticeApi.SerializationPOJO;

import io.restassured.RestAssured;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class SerializeTest {

    public static void main(String[] args) {
        RestAssured.baseURI = "https://rahulshettyacademy.com";
        AddPlacePojo p  = new AddPlacePojo();
        p.setAccuracy(50);
        p.setName("Frontline house");
        p.setPhone_number("(+91) 983 893 3937");
        p.setAddress("29, side layout, cohen 09");
        p.setWebsite("http://google.com");
        p.setLanguage("French-IN");

        LocationPojo l = new LocationPojo();
        l.setLat(-38.383494);
        l.setLng(33.427362);
        p.setLocation(l);

        List<String> types = new ArrayList<String>();
        types.add("shoe park");
        types.add("shop");
        p.setTypes(types);

        String response = given().log().all().
                queryParam("key","qaclick123")
                .header("Content-Type","application/json")
                .body(p)
                .when().post("/maps/api/place/add/json")
                .then().assertThat() // then().log().all() -> this can be used in this step if you want to log the response
                .statusCode(200)
                .body("scope",equalTo("APP"))
                .header("Content-Type","application/json;charset=UTF-8")
                .extract().response().asString();

        System.out.println(response);
    }
}
