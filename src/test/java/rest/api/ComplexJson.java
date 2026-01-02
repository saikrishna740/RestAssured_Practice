package rest.api;

import file.payload;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

public class ComplexJson {

    @Test
    public static void main(String[] args) {

        JsonPath json = JsonPath.from(payload.coursePrice());
       int count = json.getInt("courses.size()");
       System.out.println(count);
       int amount=json.getInt("dashboard.purchaseAmount");
        System.out.println(amount);
        String firsttittle=json.getString("courses[0].title");
        System.out.println(firsttittle);
        String lasttittle=json.getString("courses[2].title");
        int price=json.getInt("courses[2].price");
        System.out.println(price);
        for (int i=0;i<count;i++) {
           System.out.println(json.get("courses["+i+"].title").toString());
           System.out.println(json.get("courses["+i+"].price").toString());
            System.out.println(json.get("courses["+i+"].copies").toString());


        }
        System.out.println("print the copies RPA of course copies");

        for (int i=0;i<count;i++) {
            String cousetitles=json.get("courses[" + i + "].title");
            if(cousetitles.equalsIgnoreCase("RPA"))
            {
                System.out.println(json.get("courses[" + i + "].copies").toString());
                break;
            }


        }

    }
}

