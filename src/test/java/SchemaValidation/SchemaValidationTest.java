package SchemaValidation;

import org.testng.annotations.Test;


import io.restassured.RestAssured;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import java.io.File;

//import io.restassured.module.jsv.JsonSchemaValidator;
public class SchemaValidationTest {

	
	@Test 
	public void getSchemaValidationTest()
	{
		RestAssured.baseURI ="https://gorest.co.in";
		
		RestAssured.given().log().all()
			.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
		.when().log().all()
			.get("/public/v2/users")
		.then()
			.assertThat().statusCode(200)
			.and()
			.body(matchesJsonSchemaInClasspath("GetUserSchema.json")); //static import 
		
		//			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("GetUserSchema"));
			

	}
	public void postSchemaValidationTest(){

		RestAssured.baseURI ="https://gorest.co.in";
		
		RestAssured.given().log().all()
			.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
			.body(new File("../ApiRestAssured/src/resources/jsons/CreateUser.json"))
			.when().log().all();
				
			
	}
	
	
}
