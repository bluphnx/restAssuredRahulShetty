package restAssuredRahulShetty;

import static io.restassured.RestAssured.given;

public class GetCourseDetailsOauthResponse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String response = given().log().all()
				.queryParams("access_token", "QC0dEXC42t+2HJ1zjNGQYA==")
				.when().log().all()
				.post("https://rahulshettyacademy.com/oauthapi/getCourseDetails").asString();

		System.out.println(response);
	}

}
