package getApiTestBDD;

import static io.restassured.RestAssured.*;
import java.util.HashMap;
import java.util.Map;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GetUserWithQueryParam {

	@Test
	public void getUser() {
		RestAssured.baseURI = ("https://gorest.co.in/");
		given().log().all()
				.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
				.queryParam("name", "Naveen").queryParam("status", "active").when().log().all().get("/public/v2/users")
				.then().log().all().statusCode(200).and().contentType(ContentType.JSON);

	}

	@Test
	public void GetUserWithQueryParamWtihHasmap() {
		RestAssured.baseURI = ("https://gorest.co.in/");
		Map<String, String> userQueryParm = new HashMap<String, String>();
		userQueryParm.put("name", "Naveen");
		userQueryParm.put("status", "active");
		userQueryParm.put("gender", "male");

		given().log().all()
				.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
				.queryParams(userQueryParm).when().get("/public/v2/users").then().log().all().statusCode(200).and()
				.contentType(ContentType.JSON);

	}
}
