package rest.api;

import file.payload;
import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.restassured.path.json.JsonPath;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DynamicJson {

    @Test(dataProvider = "bookdetails")
    public void AddBook(String isbn, String aisle) {
        RestAssured.baseURI = "http://216.10.245.166";

        given()
                .header("Content-Type","application/json")
                .body(payload.addbook(isbn,aisle))
                .when()
                .post("/Library/Addbook.php")
                .then().log().all()
                .assertThat()
                .statusCode(200).extract().response();

    }

    @DataProvider(name="bookdetails")
    public Object[][] getdata()
    {
        return new Object[][] {{"jrfe","1234"},{"gsfs","6545"},{"sfhj","45543"}};
    }





}
