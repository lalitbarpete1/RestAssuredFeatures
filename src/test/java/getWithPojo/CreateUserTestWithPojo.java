package getWithPojo;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

// Cannot serialize object because no JSON serializer found in classpath. Please put Jackson (Databind), Gson, Johnzon, or Yasson in the classpath.



public class CreateUserTestWithPojo {
	
	public String getRandonEmail() {
		return "Lalit" + System.currentTimeMillis() + "@test.com";
	}

	@Test
	public void createUser() {
		RestAssured.baseURI = "https://gorest.co.in";
		User userdata = new User ("Lalit",getRandonEmail(),"male","active");
	// 1 POST 
		
		Integer userID =
		given().log().all()
			.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
			.contentType(ContentType.JSON)
			.body(userdata) //  automatically be serialized to JSON or XML and sent with the request 
		.when().log().all()
			.post("/public/v2/users/")
		.then().log().all()
			.statusCode(201)
			.extract().path("id");
		System.out.println(userID);
		System.out.println("-----------------------------");
		// Validate 
		//2 Get call 
		given().log().all()	
			.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
		.when().log().all()
			.get("/public/v2/users/"+userID)
		.then().log().all()
			.assertThat()
			.statusCode(200)
			.and()
			.body("id", equalTo(userID)); //import static org.hamcrest.Matchers.*;
	}
}
