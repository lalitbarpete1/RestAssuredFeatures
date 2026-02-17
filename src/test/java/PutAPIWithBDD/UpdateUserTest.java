package PutAPIWithBDD;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.*;


public class UpdateUserTest {

	public String createRandomEmailId() {
		return "Automation" + System.currentTimeMillis() + "@Test.com";
	}

	// Step 1 : Create User with the POJO serialization concept 
	@Test
	public void createUser() {
		RestAssured.baseURI = "https://gorest.co.in";
		User userdata = new User ("Lalit",createRandomEmailId(),"female","active");
	Integer userid =	
	given().log().all()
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
	
	// Step 2 : Get CALL 
		given().log().all()
			.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
			.contentType(ContentType.JSON)
	.when().log().all()
			.get("/public/v2/users/"+userid)
	.then().log().all()
			.assertThat()
			.statusCode(200)
			.and()
			.body("id", equalTo (userid)); //import static org.hamcrest.Matchers.*;
	// Step 3 : do a PUT call and update using the getter and setter 
		// before givn update the name 
			
		userdata.setName( "Lalit Bhai");
		userdata.setGender("male");
		userdata.setStatus("active");
	given().log().all()
			.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
			.contentType(ContentType.JSON)
			.body(userdata)
	.when().log().all()
			.put("/public/v2/users/"+userid)
	.then().log().all()
			.assertThat()
			.statusCode(200)
			.body("id", equalTo(userid))
			.body("name", equalTo(userdata.getName()))
			.body("gender", equalTo(userdata.getGender()));
	//Step 4 check the update value  using the get call  
	given().log().all()
		.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
		.contentType(ContentType.JSON)
	.when().log().all()
		.get("/public/v2/users/"+userid)
	.then().log().all()
		.assertThat()
		.statusCode(200)
		.body("id", equalTo(userid))
		.body("name", equalTo(userdata.getName()))
		.body("gender", equalTo(userdata.getGender()));
	}
}

