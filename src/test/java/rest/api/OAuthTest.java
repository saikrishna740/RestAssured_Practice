package rest.api;
import file.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;
import rest.api.POJO.GetCourse;
import rest.api.POJO.WebAutomation;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class OAuthTest {

    @Test
    public static void main(String[] args)
    {
       String responce = given().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
               .formParam("client_secret","erZOWM9g3UtwNRj340YYaK_W")
               .formParam("grant_type","client_credentials")
               .formParam("scope","trust")
               .when().log().all()
               .post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
       System.out.println(responce);
       JsonPath json= new  JsonPath(responce);
       String token=json.get("access_token").toString();


        GetCourse gc = given().queryParam("access_token", token)
               .when().log().all()
               .get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);

        System.out.println(gc.getLinkedIn());
        System.out.println(gc.getInstructor());
        //System.out.println(gc.getCourse().getWebAutomation());
         System.out.println(gc.getCourses().getWebAutomation().get(1).getCourseTitle());

       List<WebAutomation> Courseswebautomation=gc.getCourses().getWebAutomation();
       for (int i=0;i<Courseswebautomation.size();i++)
       {
           if (Courseswebautomation.get(i).getCourseTitle().equalsIgnoreCase("Cypress"))
           {
               System.out.println(Courseswebautomation.get(i).getCourseTitle());
              System.out.println(Courseswebautomation.get(i).getprice());
           }
       }
    }


}
