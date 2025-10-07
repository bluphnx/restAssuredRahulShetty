package restAssuredRahulShetty;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

@SuppressWarnings("unused")
public class OAuthTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String client_id = "client_id";
		String client_id_val = "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com";
		String client_secret = "client_secret";
		String client_secret_val = "erZOWM9g3UtwNRj340YYaK_W";
		String grant_type = "grant_type";
		String grant_type_val = "client_credentials";
		String scope = "scope";
		String scope_val = "trust";

//		RestAssured.baseURI = "";

		String response = given().log().all().formParams(client_id, client_id_val)
				.formParams(client_secret, client_secret_val).formParams(grant_type, grant_type_val)
				.formParams(scope, scope_val).when().log().all()
//				.post("https://rahulshettyacademy.com/oauthapi/getCourseDetails").asString();
				.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
		JsonPath jsonPath = new JsonPath(response);
		jsonPath.prettyPrint();
		System.out.println(response);

	}

}
