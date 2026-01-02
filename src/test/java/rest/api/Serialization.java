package rest.api;

import io.restassured.RestAssured;
import org.testng.annotations.Test;
import rest.api.POJO.AddPlacePojo;
import rest.api.POJO.Location;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class Serialization {

    @Test
    public static void main(String[] args)
    {

        RestAssured.baseURI = "https://rahulshettyacademy.com";

        AddPlacePojo addPlacePojo = new AddPlacePojo();
        addPlacePojo.setAccuracy(50);
        addPlacePojo.setAddress("29, side layout, cohen 09");
        addPlacePojo.setName("Frontline house");
        addPlacePojo.setWebsite("http://google.com");
        addPlacePojo.setPhone_number("(+91) 983 893 3937");
        addPlacePojo.setLanguage("English");
        List<String> mylist = new ArrayList<String>();
        mylist.add("shoe park");
        mylist.add("shop");
        addPlacePojo.setTypes(mylist);
        Location l= new Location();
        l.setLat(-38.383494);
        l.setLng(33.427362);
        addPlacePojo.setLocation(l);
       String res= given().log().all().queryParam("key","qaclick123")
                .body(addPlacePojo)
                .when().post("/maps/api/place/add/json")
                .then().assertThat().statusCode(200).extract().response().asString();
       System.out.println(res);

    }
}
