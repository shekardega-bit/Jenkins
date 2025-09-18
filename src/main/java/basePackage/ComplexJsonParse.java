package basePackage;

import files.Payload;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

	public static void main(String[] args) {
		
		JsonPath js = new JsonPath(Payload.CoursePrice());
		
		// 1. Print No of courses returned by API
		int count = js.getInt("courses.size()");
		System.out.println("No of courses: " + count);
		
		// 2. Print Purchase Amount
		int purchaseAmount = js.getInt("dashboard.purchaseAmount");
		System.out.println("Purchase Amount: " + purchaseAmount);
		
		// 3. Print Title of the first course
		String firstCourseTitle = js.getString("courses[0].title");
		System.out.println("Title of the first course: " + firstCourseTitle);
		
		// 4. Print All course titles and their respective Prices
		for(int i=0; i<count; i++)
		{
			String courseTitle = js.getString("courses["+i+"].title");
			int coursePrice = js.getInt("courses["+i+"].price");
			System.out.println("Course Title: " + courseTitle + ", Price: " + coursePrice);
		}
		
		// 5. Print no of copies sold by RPA Course
		for(int i=0; i<count; i++)
		{
			String courseTitle = js.getString("courses["+i+"].title");
			if(courseTitle.equalsIgnoreCase("RPA"))
			{
				int copiesSold = js.getInt("courses["+i+"].copies");
				System.out.println("No of copies sold by RPA Course: " + copiesSold);
				break;
			}
		}
		
		// 6. Verify if Sum of all Course prices matches with Purchase Amount
		int totalAmount = 0;
		for(int i=0; i<count; i++)
		{
			int coursePrice = js.getInt("courses["+i+"].price");
			int copiesSold = js.getInt("courses["+i+"].copies");
			totalAmount += (coursePrice * copiesSold);
		}
		System.out.println("Total Amount calculated: " + totalAmount);
		
		if(totalAmount == purchaseAmount)
		{
			System.out.println("Sum of all Course prices matches with Purchase Amount");
		}
		else
		{
			System.out.println("Sum of all Course prices does not match with Purchase Amount");
		}	
		
		
		

	}

}
