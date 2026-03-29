package PracticeApi.DeserializationPOJO;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.*;

public class Oauth {

    public static void main(String[] args) {

        RestAssured.baseURI ="https://rahulshettyacademy.com/";
        String response = given().formParam("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com").
                formParam("client_secret","erZOWM9g3UtwNRj340YYaK_W").
                formParam("grant_type","client_credentials").
                formParam("scope","trust").
                when().post("oauthapi/oauth2/resourceOwner/token").
                then().assertThat().statusCode(200).
                extract().response().asString();

        JsonPath jp = new JsonPath(response);
        String accessToken = jp.getString("access_token");
        System.out.println("Access Token: "+accessToken);

        GetCourseDetails gc  = given().queryParam("access_token",accessToken).
                when().get("oauthapi/getCourseDetails").as(GetCourseDetails.class);

        System.out.println("Instructor: "+gc.getInstructor());

        List<Api> apiCourses = gc.getCourses().getApi();

        for(int i=0;i<apiCourses.size();i++){
            if(apiCourses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing")){
                System.out.println("Price: "+apiCourses.get(i).getPrice());
                break;
            }
        }

        List<WebAutomation> webAutomationsCourses = gc.getCourses().getWebAutomation();
        for(int i=0; i<webAutomationsCourses.size();i++){
            System.out.println("CourseTitle: "+ webAutomationsCourses.get(i).getCourseTitle());
        }

        String[] titles = {"Selenium Webdriver Java", "Cypress", "Protractor"};
        ArrayList<String> a = new ArrayList<String>();

        for(int i=0;i<webAutomationsCourses.size();i++){
            a.add(webAutomationsCourses.get(i).getCourseTitle());
        }

        List<String> expectedTitle = Arrays.asList(titles);
        Assert.assertTrue(a.equals(expectedTitle));
    }
}
