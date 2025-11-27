import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class Basics {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://rahulshettyacademy.com/";

        String requestBody = "{\r\n"
                + "  \"location\": {\r\n"
                + "    \"lat\": -38.383494,\r\n"
                + "    \"lng\": 33.427362\r\n"
                + "  },\r\n"
                + "  \"accuracy\": 50,\r\n"
                + "  \"name\": \"Rahul Shetty Academy\",\r\n"
                + "  \"phone_number\": \"(+91) 983 893 3937\",\r\n"
                + "  \"address\": \"29, side layout, cohen 09\",\r\n"
                + "  \"types\": [\"shoe park\", \"shop\"],\r\n"
                + "  \"website\": \"https://rahulshettyacademy.com\",\r\n"
                + "  \"language\": \"French-IN\"\r\n"
                + "}";

        given()
        .log().all()
            .queryParam("key", "qaclick123")
            .header("Content-Type", "application/json")
            .body(requestBody)
        .when()
            .post("maps/api/place/add/json")
        .then()
            .log().all()
            .assertThat().statusCode(200);
    }
}
