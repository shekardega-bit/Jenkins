package serialization;
import java.util.ArrayList;
	import java.util.List;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import pojo.SerializePOJO;
import pojo.SerializePOJOA;

import static io.restassured.RestAssured.*;

public class SerializeClass {

	public static void main(String[] args) {
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		SerializePOJO p = new SerializePOJO();
		p.setAccuracy(50);
		p.setAddress("29, side layout, cohen 09");
		p.setLanguage("French-IN");
		p.setName("Frontline house");
		p.setPhone_number("(+91) 983 893 3937");
		p.setWebsite("http://google.com");
		
		List<String> myList = new ArrayList<String>();
		myList.add("shoe park");
		myList.add("shop");
		p.setTypes(myList);
		
		SerializePOJOA l = new SerializePOJOA();
		l.setLatitiude(-38.383494);
		l.setLongitude(33.427362);
		
		p.setLocation(l);
		
		
		
		
		
		 String res=  given().log().all().queryParam("key", "qaclick123")
		.body(p)
		.when().post("/maps/api/place/add/json")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		 
		 
		System.out.println("Response: "+res);
		

	}

}
