package basePackage;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;

public class OAuthtest {

	public static void main(String[] args) {
		
	String response =	given()
		.formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type", "client_credentials")
		.formParam("scope", "trust")
		.when().log().all()
		.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
		
		System.out.println("Post Response: \n"+response);
		JsonPath js = new JsonPath(response);
		String accessToken = js.getString("access_token");
		
		System.out.println("Access Token: "+accessToken);
		
		String r2 = given().queryParam("access_token", accessToken)
				.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails")
				.then().log().all().extract().asString();
		System.out.println("Get Response: \n"+r2);
		

	}

}
