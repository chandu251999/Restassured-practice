package PracticeApi.RestiApiStart;

import PracticeApi.files.payloads;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

    public static void main(String[] args) {
        JsonPath jp = new JsonPath(payloads.coursePrice());

        //1. Print No of courses returned by API
        int numberOfCourses = jp.getInt("courses.size()");
        System.out.println(numberOfCourses);

        //2. Print Purchase Amount
        int purchaseAmount = jp.getInt("dashboard.purchaseAmount");
        System.out.println(purchaseAmount);

        //3. Print Title of the first course
        String titleFirstCourse = jp.getString("courses[0].title");
        System.out.println(titleFirstCourse);

        //4. Print All course titles and their respective Prices

        for(int i=0; i<numberOfCourses; i++){
            String title = jp.getString("courses["+i+"].title");
            int price = jp.getInt("courses["+i+"].price");
            System.out.println(title +":"+ price);
        }

        //5. Print no of copies sold by RPA Course
        for(int i=0; i<numberOfCourses;i++){
            String actualTitle = jp.getString("courses["+i+"].title");
            if(actualTitle.equalsIgnoreCase("RPA")){
                int copies = jp.getInt("courses["+i+"].copies");
                System.out.println("Copies: " + copies);
            }
        }

        //6. Verify if Sum of all Course prices matches with Purchase Amount
        int sum = 0;
        for(int i=0; i<numberOfCourses; i++){
            int price = jp.getInt("courses["+i+"].price")*jp.getInt("courses["+i+"].copies");
            sum = sum +price;
        }
        System.out.println("Sum of all course price: " +sum);

    }
}
