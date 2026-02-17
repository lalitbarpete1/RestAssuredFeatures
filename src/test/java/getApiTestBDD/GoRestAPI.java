package getApiTestBDD;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
public class GoRestAPI {

	@Test
	public void getSingleUser() 
	{
		RestAssured.baseURI= "https://gorest.co.in";
		Response r1 =
		given()
			.header("Authorization","Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
				.when()
				.get("/public/v2/users/7772343");
		
		
		System.out.println(r1.statusCode());
		System.out.println(r1.statusLine());
		System.out.println(r1.prettyPrint());
	// validate the  json path 
	}
}