package PracticeApi.RestiApiStart;

import PracticeApi.files.payloads;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import java.io.File;

import static io.restassured.RestAssured.*;

public class BugTest {

    public static void main(String[] args) {
        RestAssured.baseURI = "https://prakashchandana3.atlassian.net";

        //Create a Bug
        String response = given().header("Content-Type","application/json").header("Authorization","Basic cHJha2FzaC5jaGFuZGFuYTNAZ21haWwuY29tOkFUQVRUM3hGZkdGMG9xWUcwVDc1WlhXZUpSVkNveDlwOXhhUmo4TDM3SUV5T01ic2MweWNMbzlib0VGR0NkcDE0X1luS2FFUmxIZnp3ZDNwbTFKbmoxTnNWVjB6S3JUMW1mWlhDWlRBdlV2Z296LTdNVTc4aUVqaWxhYjVlZmJEUWpZOGhic2Q0Wjdkc3VOamZFUVNZZFNOQ29CVXZDWlBjd1hhTTRCOVBsNThMWER5ZU43ZU5vVT0xMjdBRENDMw==").
                body(payloads.createBug()).
                when().post("/rest/api/3/issue").
                then().log().all().assertThat().statusCode(201).
                extract().response().asString();

        JsonPath jp = new JsonPath(response);
        String id = jp.getString("id");
        System.out.println("Bug Id: "+id);

        //Add Attachments
        String response1 = given().pathParam("key",id).
                header("Authorization","Basic cHJha2FzaC5jaGFuZGFuYTNAZ21haWwuY29tOkFUQVRUM3hGZkdGMG9xWUcwVDc1WlhXZUpSVkNveDlwOXhhUmo4TDM3SUV5T01ic2MweWNMbzlib0VGR0NkcDE0X1luS2FFUmxIZnp3ZDNwbTFKbmoxTnNWVjB6S3JUMW1mWlhDWlRBdlV2Z296LTdNVTc4aUVqaWxhYjVlZmJEUWpZOGhic2Q0Wjdkc3VOamZFUVNZZFNOQ29CVXZDWlBjd1hhTTRCOVBsNThMWER5ZU43ZU5vVT0xMjdBRENDMw==").
                header("X-Atlassian-Token","no-check").
                multiPart("file", new File("D:\\Apraava Mp Doc\\Grid Logo.png")).
                when().post("/rest/api/3/issue/{key}/attachments").
                then().log().all().assertThat().statusCode(200).extract().response().asString();

        //Get Issue
        given().pathParam("key",id).header("Accept","application/json").
                header("Authorization", "Basic cHJha2FzaC5jaGFuZGFuYTNAZ21haWwuY29tOkFUQVRUM3hGZkdGMG9xWUcwVDc1WlhXZUpSVkNveDlwOXhhUmo4TDM3SUV5T01ic2MweWNMbzlib0VGR0NkcDE0X1luS2FFUmxIZnp3ZDNwbTFKbmoxTnNWVjB6S3JUMW1mWlhDWlRBdlV2Z296LTdNVTc4aUVqaWxhYjVlZmJEUWpZOGhic2Q0Wjdkc3VOamZFUVNZZFNOQ29CVXZDWlBjd1hhTTRCOVBsNThMWER5ZU43ZU5vVT0xMjdBRENDMw==").
        when().get("/rest/api/3/issue/{key}").
                then().log().all().assertThat().statusCode(200);
    }
}
