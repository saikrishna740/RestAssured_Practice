package rest.api;

import file.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class RestDemo {
    public static void main(String[] args) {

        // Set Base URI
        RestAssured.baseURI = "https://rahulshettyacademy.com";

        // Step 1: Add Place
        String response = given()
                .log().all()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(payload.Addplace())
                .when()
                .post("maps/api/place/add/json")
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .header("Server", "Apache/2.4.52 (Ubuntu)")
                .extract()
                .response()
                .asString();

        System.out.println("Add Place Response:\n" + response);

        // Step 2: Extract place_id
        String placeID = null;
        if (response != null && !response.isEmpty()) {
            JsonPath jsonPath = new JsonPath(response);
            placeID = jsonPath.getString("place_id");
            System.out.println("Place ID: " + placeID);
        } else {
            System.out.println("Empty response body. Cannot extract place_id.");
            return; // Exit early if no place_id
        }

        // Step 3: Update Place with new address
        String newAddress = "70 winter walk, USA";

        String updatePayload = "{\n" +
                "  \"place_id\": \"" + placeID + "\",\n" +
                "  \"address\": \"" + newAddress + "\",\n" +
                "  \"key\": \"qaclick123\"\n" +
                "}";

        String updateResponse = given()
                .log().all()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(updatePayload)
                .when()
                .put("maps/api/place/update/json")
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .header("Server", "Apache/2.4.52 (Ubuntu)")
                .body("msg", equalTo("Address successfully updated"))
                .extract()
                .response()
                .asString();

        System.out.println("Update Place Response:\n" + updateResponse);

        String GetResponce =  given()
                .log().all()
                .queryParam("key", "qaclick123")
                .queryParam("place_id" ,placeID)
                .when().get("maps/api/place/update/json")
                .then().assertThat().statusCode(200)
                .extract()
                .response()
                .asString();
        System.out.println("Get Place Response:\n" + GetResponce);
        //Assert.assertEquals(GetResponce, updateResponse);


    }
}
