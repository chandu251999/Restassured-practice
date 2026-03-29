package PracticeApi.RequestResponseSpecBuilder;

import PracticeApi.SerializationPOJO.AddPlacePojo;
import PracticeApi.SerializationPOJO.LocationPojo;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class SpecBuilderTest {

    public static void main(String[] args) {

        AddPlacePojo p = new AddPlacePojo();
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

        RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key", "qaclick123")
                .setContentType(ContentType.JSON).build();

        RequestSpecification reqSpec = given().spec(req).body(p);

        ResponseSpecification resSpec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();

        String response = reqSpec
                .when().post("/maps/api/place/add/json")
                .then().spec(resSpec)
                .extract().response().asString();

        System.out.println(response);
    }
}
