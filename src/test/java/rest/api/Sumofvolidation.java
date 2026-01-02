package rest.api;

import file.payload;
import io.restassured.path.json.JsonPath;

public class Sumofvolidation {

    public static void main(String[] args) {
        JsonPath json = JsonPath.from(payload.coursePrice());

        int count = json.getInt("courses.size()");
        int totalAmount = 0;

        for (int i = 0; i < count; i++) {

            Integer price = json.getInt("courses[" + i + "].price");
            Integer copies = json.getInt("courses[" + i + "].copies");


            if (price != null && copies != null) {
                int amount = price * copies;
                totalAmount += amount;
                System.out.println("Course " + (i + 1) + " Amount: " + amount);
            } else {
                System.out.println("Missing price or copies for course index " + i);
            }
        }

        System.out.println("Total revenue: " + totalAmount);
    }
}
