package PracticeApi.RestiApiStart;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class StaticJsonPayloadFromExternalResource {

    @Test
    public void externalResource() throws IOException {

        RestAssured.baseURI = "https://rahulshettyacademy.com";
        String response = given().log().all().
                queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(new String(Files.readAllBytes(Path.of("C:\\Users\\chand\\OneDrive\\Desktop\\new 4.txt"))))
                .when().post("/maps/api/place/add/json")
                .then().log().all().assertThat()
                .statusCode(200)
                .body("scope", equalTo("APP"))
                .header("Content-Type", "application/json;charset=UTF-8")
                .extract().response().asString();
    }
}
