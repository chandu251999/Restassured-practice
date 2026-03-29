package stepDefinitions;

import builders.AddPlaceBuilder;
import io.cucumber.java.en.*;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import utils.RequestSpecBuilderUtil;

import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;

public class PlaceValidationsStepDefinition extends RequestSpecBuilderUtil {

    RequestSpecification reqSpec;
    ResponseSpecification resSpec;
    Response response;

    @Given("Add Place Payload with {string} {string} {string}")
    public void addPlacePayloadWith(String name, String language, String address) throws IOException {
        // Write code here that turns the phrase above into concrete actions
        reqSpec = given().spec(getRequestSpec()).body(AddPlaceBuilder.addPlacePayload(name, language, address));
    }

    @When("User calls {string} with Post http request")
    public void user_calls_with_post_http_request(String string) {
        // Write code here that turns the phrase above into concrete actions
        resSpec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
        response = reqSpec
                .when().post("/maps/api/place/add/json")
                .then().spec(resSpec)
                .extract().response();
    }

    @Then("The API call is with status code {int}")
    public void the_api_call_is_with_status_code(int int1) {
        // Write code here that turns the phrase above into concrete actions
        assertEquals(int1, response.getStatusCode());
    }

    @Then("{string} in response body is {string}")
    public void in_response_body_is(String keyValue, String expectedValue) {
        // Write code here that turns the phrase above into concrete actions
        String res = response.asString();
        JsonPath jp = new JsonPath(res);
        assertEquals(expectedValue, jp.getString(keyValue));
    }
}
