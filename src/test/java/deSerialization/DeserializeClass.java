package deSerialization;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import io.restassured.path.json.JsonPath;
import pojo.ChildClassA;
import pojo.ChildClassB;
import pojo.PojoChildClass;
import pojo.PojoClasses;

public class DeserializeClass {
	
	public static void main(String[] args) {
		//Array to validate
		String[] CourseVaildation = {"Selenium Webdriver Java","Cypress","Protractor"};

		
		//post request 
		String response =	given()
			.formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
			.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
			.formParam("grant_type", "client_credentials")
			.formParam("scope", "trust")
			.when().log().all()
			.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
			
			System.out.println("Post Response: \n"+response);
			
			
			//JsonPath to parse the response
			JsonPath js = new JsonPath(response);
			
			//Extract the access token
			String accessToken = js.getString("access_token");
			
			System.out.println("Access Token: "+accessToken);
			
			//Deserialize the response into PojoClasses
			PojoClasses course = given().queryParam("access_token", accessToken)
					.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails")
					.as(PojoClasses.class);
			
			
			//Print the values
			System.out.println("LinkedIn: "+course.getlinkedIn());
			System.out.println("Services: "+course.getServices());
			System.out.println("Instructor: "+course.getInstructor());
			System.out.println("Expertise: "+course.getExpertise());
			System.out.println("Courses: "+course.getCourses());
			
			
			//Create a ArrayList to store course titles
			ArrayList<String> courseTitles = new ArrayList<String>();
			
				//Get the list of WebAutomation courses
				List<ChildClassA> WebAutomationCourses = course.getCourses().getWebAutomation();
				
				//Iterate through the list and add course titles to the ArrayList
				for(int i=0; i<WebAutomationCourses.size(); i++)
				{
					courseTitles.add(WebAutomationCourses.get(i).getCourseTitle());
				}
		
				//Change the array to list
				List<String> expectedList = Arrays.asList(CourseVaildation);
				
				//Compare the two lists courseTitles and expectedList
				if(courseTitles.equals(expectedList))
				{
					System.out.println("Course titles match the expected list");
				}
				else
				{
					System.out.println("Course titles do not match the expected list");
				}



			
			

		
	}	
		
	

}
