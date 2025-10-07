package restAssuredRahulShetty;

//import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.path.json.JsonPath;

public class GetusingPojoClass {

	public static void main(String[] args) throws JsonMappingException, JsonProcessingException {

		// using

		String jsonString = CourseString.returString();

		ObjectMapper mapper = new ObjectMapper();

		// map json -> GetCourse object
		GetCourse gc = mapper.readValue(jsonString, GetCourse.class);

		// Access values via getters
		System.out.println("Instructor: " + gc.getInstructor());
		System.out.println("URL: " + gc.getUrl());
		System.out.println("Expertise: " + gc.getExpertise());
		System.out.println("LinkedIn: " + gc.getLinkedin());

//		System.out.println(gc.getInstructor());
//		System.out.println(gc.getCourses().getApi().get(0).getCourseTitle());
//		System.out.println(gc.getCourses().getWebAutomation().get(2).getCourseTitle());

		// Access course details
		System.out.println("\nWeb Automation Courses:");
		for (webAutomationjson c : gc.getCourses().getWebAutomation()) {
			System.out.println(c.getCourseTitle() + " - " + c.getPrice());
		}

		System.out.println("\nAPI Courses:");
		for (apijson c : gc.getCourses().getApi()) {
			System.out.println(c.getCourseTitle() + " - " + c.getPrice());
		}

		System.out.println("\nMobile Courses:");
		for (mobilejson c : gc.getCourses().getMobile()) {
			System.out.println(c.getCourseTitle() + " - " + c.getPrice());
		}

		JsonPath js = new JsonPath(CourseString.returString());

		System.out.println("---------------------------------------------------------------------------------------------------------------------------");
		System.out.println(js.prettify());

	}

}
