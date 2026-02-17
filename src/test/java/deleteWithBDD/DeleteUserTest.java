package deleteWithBDD;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class DeleteUserTest {

	
	public String randomEmaild() {
		return "automation"+System.currentTimeMillis()+"@Test.com";
	}
	@Test
	public void DeleteUserTestWithBDD() {

		// Step 1 : Get the base url 
		RestAssured.baseURI = "https://gorest.co.in";
		// give the data to create body  serialization concept 
		User userdata = new User("Lalit", randomEmaild() , "male" ,"active");
		
		//Step 2 : create a user and get the id 
		Integer userid =
		given().log().all()
			//.header("Authorization" ,"bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
			.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
			.contentType(ContentType.JSON)
			.body(userdata)
		.when().log().all()
			.post("/public/v2/users")
		.then().log().all()
			.assertThat()
			.statusCode(201)
			.extract().path("id");
	System.out.println(userid);
	System.out.println("==================================================================");
	
	// Step 3 : validate the user id is created 
	given().log().all()
		.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
		.contentType(ContentType.JSON)
	.when().log().all()
			.get("/public/v2/users/" +userid)
	.then()
		.assertThat()
		.statusCode(200)
		.and()
		.body("id ", equalTo(userid));
		System.out.println("===========================");
	// Step 4: Delete the user 
		given().log().all()
		.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
		.contentType(ContentType.JSON)
	.when().log().all()
		.delete("/public/v2/users/" +userid)
	.then()
		.assertThat()
		.statusCode(204);
		System.out.println("========================");
	// Step 5 : get the user id and validate the user is deleted properly 
		given().log().all()
		.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
		.contentType(ContentType.JSON)
	.when().log().all()
		.get("/public/v2/users/" +userid)
	.then()
		.assertThat()
		.statusCode(404)
		.and()
		.body("message", equalTo("Resource not found"));
		System.out.println("==========");
	}
}
