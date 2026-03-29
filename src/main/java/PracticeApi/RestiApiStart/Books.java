package PracticeApi.RestiApiStart;

import PracticeApi.files.payloads;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class Books {

    //Parameterize the API Tests with multiple data set
    @Test(dataProvider = "BooksData")
    public void addBook(String isbn, String aisle){
        RestAssured.baseURI = "http://216.10.245.166";
        String response = given().headers("Content-Type","application/json").
                body(payloads.addBook(isbn,aisle)).
                when().post("/Library/Addbook.php").
                then().log().all().assertThat().statusCode(200).
                extract().response().asString();

        JsonPath jp = new JsonPath(response);
        String id = jp.getString("ID");
        System.out.println("BookID: "+id);
    }

    @DataProvider(name="BooksData")
    public Object[][] getData(){
        return new Object[][]{{"asd","839"},{"kei","930"},{"dlo","478"}};
    }
}
