package PracticeApi.RestiApiStart;

import PracticeApi.files.payloads;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SumValidation {

    //6. Verify if Sum of all Course prices matches with Purchase Amount
    @Test
    public void sumOfCourses(){
        JsonPath jp = new JsonPath(payloads.coursePrice());
        int numberOfCourses = jp.getInt("courses.size()");
        int sum = 0;
        for(int i=0; i<numberOfCourses; i++){
            int price = jp.getInt("courses["+i+"].price")*jp.getInt("courses["+i+"].copies");
            sum = sum +price;
        }
        System.out.println(sum);
        int purchaseAmount = jp.getInt("dashboard.purchaseAmount");
        Assert.assertEquals(sum,purchaseAmount);
    }
}
