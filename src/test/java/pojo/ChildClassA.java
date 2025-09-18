package pojo;

public class ChildClassA {
	
	private String CourseTitle;
	private String Price;
	
	
	
	
	public String getCourseTitle() {
		return CourseTitle;
	}
	public void setCourseTitle(String courseTitle) {
		CourseTitle = courseTitle;
	}
	public String getPrice() {
		return Price;
	}
	public void setPrice(String price) {
		Price = price;
	}
	@Override
	public String toString() {
		return "ChildClassA [CourseTitle=" + CourseTitle + ", Price=" + Price + "]";
	}

}
