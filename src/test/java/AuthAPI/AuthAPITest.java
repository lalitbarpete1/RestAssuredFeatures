package AuthAPI;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class AuthAPITest {

	@Test
	public void basicAuthAPITest() {
		RestAssured.baseURI = "https://the-internet.herokuapp.com";
		given().log().all()
			.auth()
			.basic("admin", "admin")
		.when().log().all()
			.get("/basic_auth")
		.then().log().all()
			.assertThat()
			.statusCode(200);	
	}
	@Test
	public void digestiveAuthAPITest() {
		RestAssured.baseURI = "https://postman-echo.com";
		given().log().all()
			.auth()
			.digest("postman", "password")
		.when().log().all()
			.get("/digest-auth")
		.then().log().all()
			.assertThat()
			.statusCode(200)
			.extract().path("authenticated", "true");	
}	@Test
	public void preemptiveAuthAPITest() {
	RestAssured.baseURI = "https://the-internet.herokuapp.com";
	given().log().all()
		.auth()
		.preemptive().basic("admin", "admin")
	.when().log().all()
		.get("/basic_auth")
	.then().log().all()
		.assertThat()
		.statusCode(200);
}
}