package basePackage;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import files.Payload;
import files.ReusableMethods;

public class BasicApi {

	public static void main(String[] args) {

		RestAssured.baseURI = "https://rahulshettyacademy.com";
		
		// Add Place = Post
		String response = given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
				.body(Payload.AddPlace())
				.when().post("/maps/api/place/add/json")
				.then().log().all().assertThat().statusCode(200)
				.body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)").extract().response()
				.asString();

		System.out.println(response);
		JsonPath js = ReusableMethods.rawToJson(response);

		String placeID = js.get("place_id");
		System.out.println(placeID);

		// Update Place = Put

		given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
				.body("{\r\n" + "\"place_id\":\"" + placeID + "\",\r\n" + "\"address\":\"70 Summer walk, USA\",\r\n"
						+ "\"key\":\"qaclick123\"\r\n" + "}\r\n" + "")
				.when().put("/maps/api/place/update/json")
				.then().assertThat().log().all().statusCode(200)
				.body("msg", equalTo("Address successfully updated"));
		
		// Get Place = Get
		
		String getPlaceResponse = given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeID)
				.when().get("/maps/api/place/get/json")
				.then().assertThat().log().all().statusCode(200).extract().response().asString();
		
		System.out.println(getPlaceResponse);
		
		JsonPath js1 = ReusableMethods.rawToJson(getPlaceResponse);
		String actualAddress = js1.getString("address");
		System.out.println(actualAddress);
		String expectedAddress = "70 Summer walk, USA";
		if(actualAddress.equalsIgnoreCase(expectedAddress))
		{
			System.out.println("Address is successfully updated");
		}
		else
		{
			System.out.println("Address is not updated");
		}
		
		// Delete Place = Delete
		given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
		.body("{\r\n" + "\"place_id\":\""+placeID+"\"\r\n" + "}\r\n" + "")
		.when().delete("/maps/api/place/delete/json")
		.then().assertThat().log().all().statusCode(200)
		.body("status", equalTo("OK"));

	}

}
